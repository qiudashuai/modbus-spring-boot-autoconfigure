package com.dashuai.modbus.param;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2024/8/21
 */
public class BatchReadParam {


    int slaveId;

    int offset;


    public BatchReadParam(int slaveId, int offset) {
        this.slaveId = slaveId;
        this.offset = offset;
    }

    public int getSlaveId() {
        return slaveId;
    }

    public void setSlaveId(int slaveId) {
        this.slaveId = slaveId;
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    @Override
    public String toString() {
        return "BatchReadParam{" +
                "slaveId=" + slaveId +
                ", offset=" + offset +
                '}';
    }
}
