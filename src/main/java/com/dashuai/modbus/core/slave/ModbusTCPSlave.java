package com.dashuai.modbus.core.slave;

import com.dashuai.modbus.config.CoilProperties;
import com.dashuai.modbus.config.InputProperties;
import com.dashuai.modbus.config.ProcessImageProperties;
import com.dashuai.modbus.config.RegisterProperties;
import com.serotonin.modbus4j.BasicProcessImage;
import com.serotonin.modbus4j.exception.ModbusInitException;
import com.serotonin.modbus4j.ip.tcp.TcpSlave;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2024/8/21
 */
public class ModbusTCPSlave extends TcpSlave implements Runnable {



    @Override
    public void run() {

        try {
            System.out.println("Modbus slave starting...");
            // 这个方法内部会阻塞
            this.start();
            System.out.println("Modbus slave started successfully.");
        } catch (ModbusInitException e) {
            e.printStackTrace();
            System.out.println("Modbus slave failed to start.");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Unexpected exception: " + e.getMessage());
        }
    }


    public ModbusTCPSlave(int port, boolean encapsulated, List<ProcessImageProperties> processImageList) {

        super(port, encapsulated);
        initProcessImage(processImageList);
    }


    private void initProcessImage(List<ProcessImageProperties> processImageList) {

        if (processImageList != null && processImageList.size() > 0) {
            for (ProcessImageProperties properties : processImageList) {

                final int slaveId = properties.getSlaveId();

                BasicProcessImage processImage = new BasicProcessImage(slaveId);

                // 设置线圈
                final List<CoilProperties> coilList = properties.getCoils();
                for (CoilProperties coilProperties : coilList) {

                    final int offset = coilProperties.getOffset();
                    final boolean value = coilProperties.getValue();
                    processImage.setCoil(offset, value);
                }

                // 设置输入
                final List<InputProperties> inputList = properties.getInputs();
                for (InputProperties inputProperties : inputList) {

                    final int offset = inputProperties.getOffset();
                    final boolean value = inputProperties.getValue();
                    processImage.setInput(offset, value);
                }

                // 设置保持寄存器
                final RegisterProperties holdingRegister = properties.getHoldingRegister();
                final int holdingStartOffset = holdingRegister.getStartOffset();
                final int holdingCount = holdingRegister.getCount();
                processImage.setHoldingRegister(holdingStartOffset, new short[holdingCount]);

                // 设置输入寄存器
                final RegisterProperties inputRegister = properties.getInputRegister();
                final int inputStartOffset = inputRegister.getStartOffset();
                final int inputCount = inputRegister.getCount();
                processImage.setInputRegister(inputStartOffset, new short[inputCount]);

                // 将 processImage 添加到从设备
                this.addProcessImage(processImage);
            }
        }
    }

}
