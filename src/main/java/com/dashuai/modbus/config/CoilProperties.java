package com.dashuai.modbus.config;

import lombok.Data;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2024/8/22
 */
@Data
public class CoilProperties {


    private int offset;

    private boolean value = false;

}