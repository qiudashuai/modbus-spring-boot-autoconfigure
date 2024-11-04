package com.dashuai.service;

import com.dashuai.modbus.config.TCPSlaveAutoConfiguration;
import com.dashuai.modbus.core.slave.ModbusTCPSlave;
import com.serotonin.modbus4j.BasicProcessImage;
import com.serotonin.modbus4j.exception.ModbusInitException;
import com.serotonin.modbus4j.ip.tcp.TcpSlave;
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
 * @date 2024/8/22
 */
@ContextConfiguration(classes = TCPSlaveAutoConfiguration.class)
@SpringBootTest
public class SlaveTest {


    @Autowired
    private ModbusTCPSlave modbusTCPSlave;


    public static void main(String[] args) {

        // 创建 Modbus TCP 从设备
        TcpSlave slave = new TcpSlave(1502, false);

        // 配置从设备的进程映像
        BasicProcessImage processImage = new BasicProcessImage(1); // 设备 ID 为 1
        // 01功能码
        processImage.setCoil(0, true); // 设置初始线圈状态
        // 02功能码
        processImage.setInput(100, true);
        // 03功能码
        processImage.setHoldingRegister(200, new short[100]);
        // 04功能码
        processImage.setInputRegister(300, new short[100]);


        // 配置从设备的进程映像
        BasicProcessImage processImage2 = new BasicProcessImage(2); // 设备 ID 为 1
        // 01功能码
        processImage2.setCoil(0, true); // 设置初始线圈状态
        // 02功能码
        processImage2.setInput(100, true);
        // 03功能码
        processImage2.setHoldingRegister(200, new short[100]);
        // 04功能码
        processImage2.setInputRegister(300, new short[100]);

        slave.addProcessImage(processImage);
        slave.addProcessImage(processImage2);

        try {
            // 启动从设备
            slave.start();

            System.out.println("Modbus Slave 已启动，监听端口: " + 1502);

            // 运行直到手动停止
            Thread.sleep(Long.MAX_VALUE);

        } catch (ModbusInitException | InterruptedException e) {
            e.printStackTrace();
        } finally {
            // 关闭从设备
            slave.stop();
        }
    }

    @Test
    public void testModbusSlave() {

        System.out.println("我启动了slave~~~~~");
        System.out.println("modbusTCPSlave = " + modbusTCPSlave);
        try {
            Thread.sleep(600000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
