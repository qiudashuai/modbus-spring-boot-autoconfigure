package com.dashuai.service;

import com.dashuai.modbus.config.ModbusAutoConfiguration;
import com.dashuai.modbus.core.ModbusTCPMaster;
import com.serotonin.modbus4j.code.DataType;
import com.serotonin.modbus4j.exception.ErrorResponseException;
import com.serotonin.modbus4j.exception.ModbusTransportException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2023/8/4
 */
@ContextConfiguration(classes = ModbusAutoConfiguration.class)
@SpringBootTest
public class FloatTest {


    @Autowired
    private ModbusTCPMaster modbusTCPMaster;

    // TODO 测试读取不到数据的异常。有连接，但是从设备没有开辟这个寄存器：com.serotonin.modbus4j.exception.ErrorResponseException: Illegal data address。
    //  没开连接：com.serotonin.modbus4j.exception.ModbusTransportException: java.net.ConnectException: Connection refused: connect。
    //  slaveId不正确：com.serotonin.modbus4j.exception.ErrorResponseException: Illegal function
    // TODO 在执行异常的时候，那么当前执行的方法该如何正确处理？不能返回默认值，那么最好是抛出异常


    @Test
    public void readCoilStatus() throws ErrorResponseException, ModbusTransportException {

        Boolean value = modbusTCPMaster.readCoilStatus(1, 100);
        System.out.println("value = " + value);
        value = modbusTCPMaster.readCoilStatus("192.168.11.126", 502, 1, 100);
        System.out.println("value = " + value);
    }


    @Test
    public void readInputStatus() throws ErrorResponseException, ModbusTransportException {

        Boolean value = modbusTCPMaster.readInputStatus(2, 200);
        System.out.println("value = " + value);
        value = modbusTCPMaster.readInputStatus("192.168.11.126", 502, 2, 200);
        System.out.println("value = " + value);

    }


    @Test
    public void readHoldingRegister() throws ErrorResponseException, ModbusTransportException {
        // TODO 测试一下读取 双精度的浮点数。测试成功，可以读取到
        final Double value = modbusTCPMaster.readHoldingRegister(3, 300, DataType.EIGHT_BYTE_FLOAT, Double.class);
        final Number value2 = modbusTCPMaster.readHoldingRegister(3, 300, DataType.EIGHT_BYTE_FLOAT);
        System.out.println("value = " + value);
        System.out.println("value2 = " + value2);
        final Number value3 = modbusTCPMaster.readHoldingRegister("192.168.11.126", 502, 3, 300, DataType.FOUR_BYTE_FLOAT_SWAPPED);
        System.out.println("value3 = " + value3);
        final Float value4 = modbusTCPMaster.readHoldingRegister("192.168.11.126", 502, 3, 300, DataType.FOUR_BYTE_FLOAT_SWAPPED, Float.class);
        System.out.println("value4 = " + value4);
    }


    @Test
    public void read03Short() throws ErrorResponseException, ModbusTransportException {

        Short value = modbusTCPMaster.read03Short(4, 400);
        System.out.println("value = " + value);
        value = modbusTCPMaster.read03Short("192.168.11.126", 502, 4, 400);
        System.out.println("value = " + value);
    }


    @Test
    public void read03UnsignedShort() throws ErrorResponseException, ModbusTransportException {

        Short value = modbusTCPMaster.read03UnsignedShort(5, 500);
        System.out.println("value = " + value);
        value = modbusTCPMaster.read03UnsignedShort("192.168.11.126", 502, 5, 500);
        System.out.println("value = " + value);
    }


    @Test
    public void read03FloatABCD() throws ErrorResponseException, ModbusTransportException {

        Float value = modbusTCPMaster.read03FloatABCD(6, 600);
        System.out.println("value = " + value);
        value = modbusTCPMaster.read03FloatABCD("192.168.11.126", 502, 6, 600);
        System.out.println("value = " + value);
    }


    @Test
    public void read03FloatCDAB() throws ErrorResponseException, ModbusTransportException {

        Float value = modbusTCPMaster.read03FloatCDAB(7, 700);
        System.out.println("value = " + value);
        value = modbusTCPMaster.read03FloatCDAB("192.168.11.126", 502, 7, 700);
        System.out.println("value = " + value);
    }


    // TODO 以下两个方式测试失败，读取不到真实的数据，不确定是客户端的原因还是代码的原因
    /*@Test
    public void read03FloatBADC() throws ErrorResponseException, ModbusTransportException {

        final Float value = modbusTCPMaster.read03FloatBADC(8, 800);
        System.out.println("value = " + value);
    }


    @Test
    public void read03FloatDCBA() throws ErrorResponseException, ModbusTransportException {

        final Float value = modbusTCPMaster.read03FloatDCBA(8, 800);
        System.out.println("value = " + value);
    }*/


    @Test
    public void ipTest() {

        String ip = "127.0.0.1";
        String regex = "^((25[0-5]|2[0-4]\\d|[01]?\\d\\d?)\\.){3}(25[0-5]|2[0-4]\\d|[01]?\\d\\d?)$";
        System.out.println(ip.matches(regex));

    }

}
