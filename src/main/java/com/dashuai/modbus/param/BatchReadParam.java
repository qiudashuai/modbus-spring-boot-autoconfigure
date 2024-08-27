package com.dashuai.modbus.param;

import lombok.Data;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2024/8/21
 */
@Data
public class BatchReadParam {


    int slaveId;

    int offset;


    public BatchReadParam(int slaveId, int offset) {
        this.slaveId = slaveId;
        this.offset = offset;
    }

}
