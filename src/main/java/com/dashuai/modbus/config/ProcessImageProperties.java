package com.dashuai.modbus.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2024/8/22
 */
//@ConfigurationProperties(prefix = ProcessImageProperties.MODBUS_TCP_SLAVE_IMAGE_PREFIX)
public class ProcessImageProperties {


    public static final String MODBUS_TCP_SLAVE_IMAGE_PREFIX = "modbus.tcp.slave.process-images";

    private int slaveId;

    private List<CoilProperties> coils;

    private List<InputProperties> inputs;

    private RegisterProperties holdingRegister;

    private RegisterProperties inputRegister;


    public int getSlaveId() {
        return slaveId;
    }

    public void setSlaveId(int slaveId) {
        this.slaveId = slaveId;
    }

    public List<CoilProperties> getCoils() {
        return coils;
    }

    public void setCoils(List<CoilProperties> coils) {
        this.coils = coils;
    }

    public List<InputProperties> getInputs() {
        return inputs;
    }

    public void setInputs(List<InputProperties> inputs) {
        this.inputs = inputs;
    }

    public RegisterProperties getHoldingRegister() {
        return holdingRegister;
    }

    public void setHoldingRegister(RegisterProperties holdingRegister) {
        this.holdingRegister = holdingRegister;
    }

    public RegisterProperties getInputRegister() {
        return inputRegister;
    }

    public void setInputRegister(RegisterProperties inputRegister) {
        this.inputRegister = inputRegister;
    }

    @Override
    public String toString() {
        return "ProcessImageProperties{" +
                "slaveId=" + slaveId +
                ", coils=" + coils +
                ", inputs=" + inputs +
                ", holdingRegister=" + holdingRegister +
                ", inputRegister=" + inputRegister +
                '}';
    }
}
