package com.syntecx.pooledin.Model;

import java.io.Serializable;

/**
 * Created by Faizan.
 */

public class ContactModel implements Serializable {

    public String contact_id;
    public String sub_id;
    public String contact_sub_id;
    public String contact_prov_id;
    public String contact_party;
    public String contact_name;
    public String contact_status;
    public String contact_sdt;
    public String contact_udt;
    public String contact_edt;
    public String sub_provider_ident;
    public String sub_image;


    public String team_id;
    public String team_name;
    public String team_desc;
    public String team_creater_id;
    public String isGroup;




    public ContactModel() {
    }

//    @Override
//    public String toString() {
//        return filePath;
//    }
}
