package com.dashuai.service;

import com.dashuai.modbus.config.TCPMasterAutoConfiguration;
import com.dashuai.modbus.core.master.ModbusTCPMaster;
import com.dashuai.modbus.param.BatchReadParam;
import com.serotonin.modbus4j.code.DataType;
import com.serotonin.modbus4j.exception.ErrorResponseException;
import com.serotonin.modbus4j.exception.ModbusInitException;
import com.serotonin.modbus4j.exception.ModbusTransportException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2023/8/4
 */
@ContextConfiguration(classes = TCPMasterAutoConfiguration.class)
@SpringBootTest
public class MasterTest {


    @Autowired
    private ModbusTCPMaster modbusTCPMaster;


    @Test
    public void readCoilStatus() throws ErrorResponseException, ModbusTransportException, ModbusInitException {

        // 使用默认的master进行读取
        Boolean value = modbusTCPMaster.readCoilStatus(1, 10);
        System.out.println("default,slaveId:1,address:10,value = " + value);
        value = modbusTCPMaster.readCoilStatus(1, 11);
        System.out.println("default,slaveId:1,address:11,value = " + value);
        // 指定ip进行读取，默认的master也可以进行指定ip读取
        value = modbusTCPMaster.readCoilStatus("192.168.11.194", 1502, 1, 10);
        System.out.println("ip:192.168.11.194,port:1502,slaveId:2,address:10,value = " + value);
        value = modbusTCPMaster.readCoilStatus("192.168.11.194", 1502, 1, 11);
        System.out.println("ip:192.168.11.194,port:1502,slaveId:2,address:11,value = " + value);
    }


    @Test
    public void readInputStatus() throws ErrorResponseException, ModbusTransportException, ModbusInitException {

        // 使用默认的master进行读取
        Boolean value = modbusTCPMaster.readInputStatus(2, 100);
        System.out.println("default,slaveId:2,address:100,value = " + value);
        value = modbusTCPMaster.readInputStatus(2, 101);
        System.out.println("default,slaveId:2,address:101,value = " + value);
        // 指定ip进行读取
        value = modbusTCPMaster.readInputStatus("192.168.11.195", 1502, 2, 100);
        System.out.println("ip:192.168.11.194,port:1502,slaveId:2,address:100,value = " + value);
        value = modbusTCPMaster.readInputStatus("192.168.11.194", 1502, 2, 101);
        System.out.println("ip:192.168.11.194,port:1502,slaveId:2,address:101,value = " + value);
    }


    @Test
    public void readHoldingRegister() throws ErrorResponseException, ModbusTransportException, ModbusInitException {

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
    public void read03Short() throws ErrorResponseException, ModbusTransportException, ModbusInitException {

        Short value = modbusTCPMaster.read03Short(3, 200);
        System.out.println("default,slaveId:3,address:200,value = " + value);
        value = modbusTCPMaster.read03Short(3, 201);
        System.out.println("default,slaveId:3,address:201,value = " + value);

        value = modbusTCPMaster.read03Short("192.168.11.194", 1502, 3, 200);
        System.out.println("ip:192.168.11.194,port:1502,slaveId:3,address:200,value = " + value);
        value = modbusTCPMaster.read03Short("192.168.11.194", 1502, 3, 201);
        System.out.println("ip:192.168.11.194,port:1502,slaveId:3,address:201,value = " + value);
    }


    @Test
    public void read03UnsignedShort() throws ErrorResponseException, ModbusTransportException, ModbusInitException {

        Short value = modbusTCPMaster.read03UnsignedShort(5, 500);
        System.out.println("value = " + value);
        value = modbusTCPMaster.read03UnsignedShort("192.168.11.126", 502, 5, 500);
        System.out.println("value = " + value);
    }


    @Test
    public void read03FloatABCD() throws ErrorResponseException, ModbusTransportException, ModbusInitException {

        Float value = modbusTCPMaster.read03FloatABCD(4, 300);
        System.out.println("default,slaveId:4,address:300,value = " + value);
        value = modbusTCPMaster.read03FloatABCD(4, 302);
        System.out.println("default,slaveId:4,address:302,value = " + value);

        value = modbusTCPMaster.read03FloatABCD("192.168.11.194", 1502, 4, 300);
        System.out.println("ip:192.168.11.194,port:1502,slaveId:4,address:300,value = " + value);
        value = modbusTCPMaster.read03FloatABCD("192.168.11.194", 1502, 4, 302);
        System.out.println("ip:192.168.11.194,port:1502,slaveId:4,address:302,value = " + value);
    }


    @Test
    public void read03FloatCDAB() throws ErrorResponseException, ModbusTransportException, ModbusInitException {

        Float value = modbusTCPMaster.read03FloatCDAB(7, 700);
        System.out.println("value = " + value);
        value = modbusTCPMaster.read03FloatCDAB("192.168.11.126", 502, 7, 700);
        System.out.println("value = " + value);
    }


    @Test
    public void ipTest() {

        String ip = "127.0.0.1";
        String regex = "^((25[0-5]|2[0-4]\\d|[01]?\\d\\d?)\\.){3}(25[0-5]|2[0-4]\\d|[01]?\\d\\d?)$";
        System.out.println(ip.matches(regex));

    }

    @Test
    public void testBatchRead() throws ModbusTransportException, ErrorResponseException {

        final ArrayList<BatchReadParam> batchReadParamList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            final BatchReadParam batchReadParam = new BatchReadParam(5, 400 + i);
            batchReadParamList.add(batchReadParam);
        }

        final Map<Integer, Short> resultMap = modbusTCPMaster.batchRead(batchReadParamList,
                DataType.TWO_BYTE_INT_SIGNED, Short.class);
        System.out.println("default,slaveId:5,address:400~404,resultMap = " + resultMap);
    }


    @Test
    public void testBatchRead2() throws ModbusTransportException, ErrorResponseException, ModbusInitException {

        List<Integer> floatOffsets = Arrays.asList(400, 402, 404, 406, 408);

        final Map<Integer, Float> resultMap = modbusTCPMaster.batchRead("192.168.11.194", 1502,5,
                floatOffsets, DataType.FOUR_BYTE_FLOAT, Float.class);
        System.out.println("ip:192.168.11.194,port:1502,slaveId:5,address:400~408,resultMap = " + resultMap);
    }

    @Test
    public void testWriteCoil() throws ModbusTransportException {

        final boolean result = modbusTCPMaster.writeCoil(6, 600, true);
        System.out.println("default,slaveId:6,address:600,result = " + result);
    }


    @Test
    public void testBatchWriteCoil() throws ModbusTransportException, ModbusInitException {

        final boolean[] writeValueArr = {true, true};
        final boolean result = modbusTCPMaster.batchWriteCoil("192.168.11.194", 1502, 6, 600, writeValueArr);
        System.out.println("ip:192.168.11.194,port:1502,slaveId:6,address:600~601,result = " + result);
    }


    @Test
    public void testWriteRegister() throws ModbusTransportException, ModbusInitException {

        final boolean result = modbusTCPMaster.writeRegister(5, 601, (short) 666);
        System.out.println("result = " + result);

        final boolean result2 = modbusTCPMaster.writeRegister("192.168.11.123", 502, 6, 701, (short) 777);
        System.out.println("result2 = " + result2);
    }


    @Test
    public void testBatchWriteRegister() throws ModbusTransportException, ModbusInitException {

        final boolean result = modbusTCPMaster.batchWriteRegister(1, 201, new short[]{111, 222, 333, 444});
        System.out.println("result = " + result);

        final boolean result2 = modbusTCPMaster.batchWriteRegister("192.168.11.180", 1502, 1, 211, new short[]{555, 666, 777, 888, 999});
        System.out.println("result2 = " + result2);
    }


    @Test
    public void testWriteHoldingRegister() throws ModbusTransportException, ErrorResponseException {

        modbusTCPMaster.writeHoldingRegister(7, 700, 11.11, DataType.FOUR_BYTE_FLOAT);
    }

}
