package com.example.demo.model;

import lombok.Data;

/**
 * @author jun
 * @date 2025-08-10
 */
@Data
public class RoomPropertyListBo extends PageRequst{
    private String province_id;
    private String city_id;
    private String county_id;

    private String zh_label;
    private String power_site_level;
    private String mains_backup_method;
    private String mains_voltage_level;
    private String mains_nature;
    private String is_cold_storage_install;


}
