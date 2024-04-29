package com.dashuai.modbus.core;

import com.serotonin.modbus4j.ModbusFactory;
import com.serotonin.modbus4j.exception.ErrorResponseException;
import com.serotonin.modbus4j.exception.ModbusTransportException;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2023/7/28
 */             // TODO 考虑在做一个接口继承这个接口，第二级的接口主要定义 master 和 slave 的行为
public interface ModbusOperations {

    ModbusFactory modbusFactory = new ModbusFactory();

    /**
     * 读取[01 Coil Status 0x]类型。开关数据，01表示功能码，0x表示地址首位为0开头
     * @param slaveId 从设备id
     * @param offset 地址位
     * @return 开关量
     */
    Boolean readCoilStatus(int slaveId, int offset)
            throws ModbusTransportException, ErrorResponseException;

    /**
     * 读取[02 Input Status 1x]类型。开关数据，02表示功能码，1x表示地址首位为1开头
     * @param slaveId 从设备id
     * @param offset 地址位
     * @return 开关量
     */
    Boolean readInputStatus(int slaveId, int offset)
            throws ModbusTransportException, ErrorResponseException;

    // TODO 考虑根据 modbus 的 dataType 和 java 的包装类型建立一个映射表，或者新增一个泛型参数，你传进来什么类型，我就返回什么类型
    /**
     * 读取[03 Holding Register 4x]类型。模拟量数据，03表示功能码，4x表示地址首位为4开头
     * @param slaveId 从设备id
     * @param offset 地址位
     * @return 模拟量 = 整数、小数
     */
    Number readHoldingRegister(int slaveId, int offset, int dataType)
            throws ModbusTransportException, ErrorResponseException;

    <T> T readHoldingRegister(int slaveId, int offset, int dataType, Class<T> returnType)
            throws ModbusTransportException, ErrorResponseException;

    /**
     * 读取[04 Input Registers 3x]类型。模拟量数据，04表示功能码，3x表示地址首位为3开头
     * @param slaveId 从设备id
     * @param offset 地址位
     * @return 模拟量 = 整数、小数
     */
    Number readInputRegisters(int slaveId, int offset, int dataType)
            throws ModbusTransportException, ErrorResponseException;

    <T> T readInputRegisters(int slaveId, int offset, int dataType, Class<T> returnType)
            throws ModbusTransportException, ErrorResponseException;

    Short read03Short(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Short read03UnsignedShort(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Float read03FloatABCD(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Float read03FloatCDAB(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Float read03FloatBADC(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Float read03FloatDCBA(int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;


    // TODO 批量读取暂时不做
}
