package com.dashuai.modbus.config;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2024/8/22
 */
public class RegisterProperties {


    private int startOffset;

    private int count;

    public int getStartOffset() {
        return startOffset;
    }

    public void setStartOffset(int startOffset) {
        this.startOffset = startOffset;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public String toString() {
        return "RegisterProperties{" +
                "startOffset=" + startOffset +
                ", count=" + count +
                '}';
    }
}
