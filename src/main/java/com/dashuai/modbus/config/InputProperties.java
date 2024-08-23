package com.dashuai.modbus.config;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2024/8/22
 */
public class InputProperties {


    private int offset;

    private boolean value = false;

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public boolean getValue() {
        return value;
    }

    public void setValue(boolean value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "InputProperties{" +
                "offset=" + offset +
                ", value=" + value +
                '}';
    }
}

