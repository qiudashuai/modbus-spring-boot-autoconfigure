package com.dashuai.modbus.config;

import com.dashuai.modbus.core.slave.ModbusTCPSlave;
import com.serotonin.modbus4j.exception.ModbusInitException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2024/8/22
 */
@EnableConfigurationProperties(TCPSlaveProperties.class)
@AutoConfigureOrder
public class TCPSlaveAutoConfiguration {

    // TODO 我忘记了是否要将这个类加入到 spring 的自动配置中去
    @Autowired
    private TCPSlaveProperties tcpSlaveProperties;


    @Bean
    public ModbusTCPSlave modbusTCPSlave() throws ModbusInitException {

        final int port = tcpSlaveProperties.getPort();
        final boolean encapsulated = tcpSlaveProperties.getEncapsulated();
        final List<ProcessImageProperties> processImageList = tcpSlaveProperties.getProcessImages();


        checkTCPSlaveParameter(port, processImageList);

        final ModbusTCPSlave modbusTCPSlave = new ModbusTCPSlave(port, encapsulated, processImageList);
        new Thread(modbusTCPSlave, "modbus-tcp-slave").start();
        return modbusTCPSlave;
    }


    private void checkTCPSlaveParameter(int port, List<ProcessImageProperties> processImageList) {

        if (port < 0 || port > 65535) {
            // TODO 抛异常
        }

        if (processImageList != null && processImageList.size() > 0) {
            for (ProcessImageProperties processImageProperties : processImageList) {

                final List<CoilProperties> coilList = processImageProperties.getCoils();
                if (coilList != null && coilList.size() > 0) {
                    for (CoilProperties coilProperties : coilList) {
                        final int offset = coilProperties.getOffset();

                        if (offset < 1 || offset > 9999) {
                            // TODO 抛异常，无法查询，地址不正确
                        }
                    }
                }

                final List<InputProperties> inputList = processImageProperties.getInputs();
                if (inputList != null && inputList.size() > 0) {
                    for (InputProperties inputProperties : inputList) {
                        final int offset = inputProperties.getOffset();

                        if (offset < 1 || offset > 9999) {
                            // TODO 抛异常，无法查询，地址不正确
                        }
                    }
                }

                final RegisterProperties holdingRegister = processImageProperties.getHoldingRegister();
                if (holdingRegister != null) {
                    final int holdingOffset = holdingRegister.getStartOffset();
                    if (holdingOffset < 1 || holdingOffset > 9999) {
                        // TODO 抛异常，无法查询，地址不正确
                    }
                }


                final RegisterProperties inputRegister = processImageProperties.getInputRegister();
                if (inputRegister != null) {
                    final int inputOffset = inputRegister.getStartOffset();
                    if (inputOffset < 1 || inputOffset > 9999) {
                        // TODO 抛异常，无法查询，地址不正确
                    }
                }

            }
        } else {
            // TODO 给出警告日志，警告未初始化地址位
        }

    }

}
