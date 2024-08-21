package com.dashuai.modbus.core;

import com.dashuai.modbus.util.CheckUtil;
import com.serotonin.modbus4j.ModbusMaster;
import com.serotonin.modbus4j.code.DataType;
import com.serotonin.modbus4j.exception.ErrorResponseException;
import com.serotonin.modbus4j.exception.ModbusInitException;
import com.serotonin.modbus4j.exception.ModbusTransportException;
import com.serotonin.modbus4j.ip.IpParameters;
import com.serotonin.modbus4j.locator.BaseLocator;
import com.serotonin.modbus4j.locator.NumericLocator;

import java.util.LinkedHashMap;
import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2023/7/28
 */
public class ModbusTCPMaster implements ModbusTCP {

    // 是否有必要考虑做一个可以切换 defaultModbusTCPMaster 的功能
    private final ModbusMaster defaultModbusTCPMaster;

    // TODO 后续在考虑多个  ModbusMaster 的情况   已完成
    private final LinkedHashMap<String, ModbusMaster> masterHashMap = new LinkedHashMap<>();


    public ModbusTCPMaster(String defaultIp, int defaultPort , List<String> ips, List<Integer> ports) {
        // TODO 考虑一下这个默认的是否有必要加入 map 中，还有 map 中的连接是否有必要提供关闭和清除的方法
        defaultModbusTCPMaster = init(defaultIp, defaultPort);

        for (int i = 0; i < ips.size(); i++) {

            final String ip = ips.get(i);
            final Integer port = ports.get(i);
            String key = ip + "_" + port;

            final ModbusMaster modbusTCPMaster = init(ip, port);
            masterHashMap.put(key, modbusTCPMaster);
        }

        System.out.println("我执行了 ModbusTCPTemplate 的构造方法");
    }

    public ModbusMaster init(String ip, Integer port) {

        IpParameters params = new IpParameters();
        params.setHost(ip);
        params.setPort(port);
        ModbusMaster modbusTCPMaster = modbusFactory.createTcpMaster(params, false);
        try {
            modbusTCPMaster.setTimeout(3000);
            modbusTCPMaster.setRetries(0);
            modbusTCPMaster.init();

        } catch (ModbusInitException e) {
            // TODO 需要保证这里出现异常了不能启动程序，或者给出提示依然能够启动
            System.out.println("初始化 modbusTCPMaster 失败");
            e.printStackTrace();
        }
        System.out.println("我执行了 ModbusTCPTemplate 的 init() 方法");

        return modbusTCPMaster;
    }


    private ModbusMaster getModbusMaster(String ip, int port) {

        String key = ip + "_" + port;
        final ModbusMaster modbusMaster = masterHashMap.get(key);
        if (modbusMaster == null) {
            // TODO 抛异常，没有对应的主设备
        }

        return modbusMaster;
    }





    private void checkParameter(String ip, int port, int slaveId, int address) {

        checkSlaveIdAndAddress(slaveId, address);
        CheckUtil.checkIPAndPort(ip, port);
    }



    @Override
    public Boolean readCoilStatus(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {
        // TODO 所有的 offset 地址都需要经过校验。符合 modbus 功能码的地址范围   已完成
        checkSlaveIdAndAddress(slaveId, offset);
        BaseLocator<Boolean> loc = BaseLocator.coilStatus(slaveId, offset);

        return defaultModbusTCPMaster.getValue(loc);
    }

    @Override
    public Boolean readCoilStatus(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        BaseLocator<Boolean> loc = BaseLocator.coilStatus(slaveId, offset);

        return modbusMaster.getValue(loc);
    }


    @Override
    public Boolean readInputStatus(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        checkSlaveIdAndAddress(slaveId, offset);
        BaseLocator<Boolean> loc = BaseLocator.inputStatus(slaveId, offset);

        return defaultModbusTCPMaster.getValue(loc);
    }

    @Override
    public Boolean readInputStatus(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        BaseLocator<Boolean> loc = BaseLocator.inputStatus(slaveId, offset);

        return modbusMaster.getValue(loc);
    }

    @Override
    public Number readHoldingRegister(int slaveId, int offset, int dataType) throws ModbusTransportException, ErrorResponseException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, dataType);

        return defaultModbusTCPMaster.getValue(loc);
    }

    @Override
    public <T> T readHoldingRegister(int slaveId, int offset, int dataType, Class<T> returnType) throws ModbusTransportException, ErrorResponseException {
// TODO 此处可以建立一个 dataType 和具体 java 数据类型对应的关系 Map，这样就可以少传一个参数进来。可是我的返回值类型就无法确认了呀。等于还是必须两个
        checkSlaveIdAndAddress(slaveId, offset);
        final Class<?> javaType = DataType.getJavaType(dataType);
        if (javaType != returnType) {
            throw new ModbusTransportException("return type error");
        }

        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, dataType);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return returnType.cast(value);
    }

    @Override
    public Number readHoldingRegister(String ip, int port, int slaveId, int offset, int dataType) throws ModbusTransportException, ErrorResponseException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, dataType);

        return modbusMaster.getValue(loc);
    }

    @Override
    public <T> T readHoldingRegister(String ip, int port, int slaveId, int offset, int dataType, Class<T> returnType) throws ModbusTransportException, ErrorResponseException {

        checkParameter(ip, port, slaveId, offset);
        final Class<?> javaType = DataType.getJavaType(dataType);
        if (javaType != returnType) {
            throw new ModbusTransportException("return type error");
        }

        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, dataType);

        final Number value = modbusMaster.getValue(loc);

        return returnType.cast(value);
    }

    @Override
    public Number readInputRegisters(int slaveId, int offset, int dataType) throws ModbusTransportException, ErrorResponseException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.inputRegister(slaveId, offset, dataType);

        return defaultModbusTCPMaster.getValue(loc);
    }

    @Override
    public <T> T readInputRegisters(int slaveId, int offset, int dataType, Class<T> returnType) throws ModbusTransportException, ErrorResponseException {

        checkSlaveIdAndAddress(slaveId, offset);
        final Class<?> javaType = DataType.getJavaType(dataType);
        if (javaType != returnType) {
            throw new ModbusTransportException("return type error");
        }

        final BaseLocator<Number> loc = NumericLocator.inputRegister(slaveId, offset, dataType);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return returnType.cast(value);
    }

    @Override
    public Number readInputRegisters(String ip, int port, int slaveId, int offset, int dataType) throws ModbusTransportException, ErrorResponseException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.inputRegister(slaveId, offset, dataType);

        return modbusMaster.getValue(loc);
    }

    @Override
    public <T> T readInputRegisters(String ip, int port, int slaveId, int offset, int dataType, Class<T> returnType) throws ModbusTransportException, ErrorResponseException {

        checkParameter(ip, port, slaveId, offset);
        final Class<?> javaType = DataType.getJavaType(dataType);
        if (javaType != returnType) {
            throw new ModbusTransportException("return type error");
        }

        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.inputRegister(slaveId, offset, dataType);

        final Number value = modbusMaster.getValue(loc);

        return returnType.cast(value);
    }

    // TODO 以上是可以确认功能码、自定义数据类型；以下是可以确认功能码和数据类型

    @Override
    public Short read03Short(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.TWO_BYTE_INT_SIGNED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.shortValue();
    }

    @Override
    public Short read03Short(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.TWO_BYTE_INT_SIGNED);

        final Number value = modbusMaster.getValue(loc);

        return value.shortValue();
    }


    @Override
    public Short read03UnsignedShort(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.TWO_BYTE_INT_UNSIGNED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.shortValue();
    }

    @Override
    public Short read03UnsignedShort(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {
        // TODO ip的格式和端口的范围需要做校验   已完成
        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.TWO_BYTE_INT_UNSIGNED);

        final Number value = modbusMaster.getValue(loc);

        return value.shortValue();
    }

    @Override
    public Integer read03Int(int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_INT_SIGNED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.intValue();
    }

    @Override
    public Integer read03Int(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_INT_SIGNED);

        final Number value = modbusMaster.getValue(loc);

        return value.intValue();
    }

    @Override
    public Integer read03IntInverse(int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_INT_SIGNED_SWAPPED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.intValue();
    }

    @Override
    public Integer read03IntInverse(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_INT_SIGNED_SWAPPED);

        final Number value = modbusMaster.getValue(loc);

        return value.intValue();
    }

    @Override
    public Integer read03IntUnsigned(int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_INT_UNSIGNED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.intValue();
    }

    @Override
    public Integer read03IntUnsigned(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_INT_UNSIGNED);

        final Number value = modbusMaster.getValue(loc);

        return value.intValue();
    }

    @Override
    public Integer read03IntUnsignedInverse(int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_INT_UNSIGNED_SWAPPED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.intValue();
    }

    @Override
    public Integer read03IntUnsignedInverse(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_INT_UNSIGNED_SWAPPED);

        final Number value = modbusMaster.getValue(loc);

        return value.intValue();
    }

    @Override
    public Long read03Long(int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_INT_SIGNED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.longValue();
    }

    @Override
    public Long read03Long(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_INT_SIGNED);

        final Number value = modbusMaster.getValue(loc);

        return value.longValue();
    }

    @Override
    public Long read03LongInverse(int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_INT_SIGNED_SWAPPED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.longValue();
    }

    @Override
    public Long read03LongInverse(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_INT_SIGNED_SWAPPED);

        final Number value = modbusMaster.getValue(loc);

        return value.longValue();
    }

    @Override
    public Long read03LongUnsigned(int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_INT_UNSIGNED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.longValue();
    }

    @Override
    public Long read03LongUnsigned(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_INT_UNSIGNED);

        final Number value = modbusMaster.getValue(loc);

        return value.longValue();
    }

    @Override
    public Long read03LongUnsignedInverse(int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_INT_UNSIGNED_SWAPPED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.longValue();
    }

    @Override
    public Long read03LongUnsignedInverse(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_INT_UNSIGNED_SWAPPED);

        final Number value = modbusMaster.getValue(loc);

        return value.longValue();
    }

    @Override
    public Float read03FloatABCD(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_FLOAT);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.floatValue();
    }

    @Override
    public Float read03FloatABCD(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_FLOAT);

        final Number value = modbusMaster.getValue(loc);

        return value.floatValue();
    }


    @Override
    public Float read03Float(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {
        return read03FloatABCD(slaveId, offset);
    }

    @Override
    public Float read03Float(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {
        return read03FloatABCD(ip, port, slaveId, offset);
    }

    @Override
    public Float read03FloatCDAB(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_FLOAT_SWAPPED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.floatValue();
    }

    @Override
    public Float read03FloatCDAB(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_FLOAT_SWAPPED);

        final Number value = modbusMaster.getValue(loc);

        return value.floatValue();
    }


    @Override
    public Float read03FloatInverse(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {
        return read03FloatCDAB(slaveId, offset);
    }

    public Float read03FloatInverse(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {
        return read03FloatCDAB(ip, port, slaveId, offset);
    }


    /*@Override
    public Float read03FloatBADC(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        // TODO 测试失败，没有测试到能够读取 Float BADC 的方法，算了，此工具包实现基础的常用功能即可
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.FOUR_BYTE_BCD_SWAPPED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.floatValue();
    }*/


    /*@Override
    public Float read03FloatDCBA(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {
        // TODO 测试失败，没有测试到能够读取 Float DCBA 的方法
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, 17);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.floatValue();
    }*/



    @Override
    public Double read03DoubleABCDEFGH(int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_FLOAT);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.doubleValue();
    }

    @Override
    public Double read03DoubleABCDEFGH(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_FLOAT);

        final Number value = modbusMaster.getValue(loc);

        return value.doubleValue();
    }

    @Override
    public Double read03Double(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        return read03DoubleABCDEFGH(slaveId, offset);
    }

    @Override
    public Double read03Double(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        return read03DoubleABCDEFGH(ip, port, slaveId, offset);
    }

    @Override
    public Double read03DoubleGHEFCDAB(int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkSlaveIdAndAddress(slaveId, offset);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_FLOAT_SWAPPED);

        final Number value = defaultModbusTCPMaster.getValue(loc);

        return value.doubleValue();
    }

    @Override
    public Double read03DoubleGHEFCDAB(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException {

        checkParameter(ip, port, slaveId, offset);
        final ModbusMaster modbusMaster = getModbusMaster(ip, port);
        final BaseLocator<Number> loc = NumericLocator.holdingRegister(slaveId, offset, DataType.EIGHT_BYTE_FLOAT_SWAPPED);

        final Number value = modbusMaster.getValue(loc);

        return value.doubleValue();
    }

    @Override
    public Double read03DoubleInverse(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        return read03DoubleGHEFCDAB(slaveId, offset);
    }

    @Override
    public Double read03DoubleInverse(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException {

        return read03DoubleGHEFCDAB(ip, port, slaveId, offset);
    }



}
