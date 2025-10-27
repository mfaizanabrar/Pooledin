package com.syntecx.pooledin.Model;

import java.io.Serializable;


/**
 * Created by Faizan.
 */

public class OrgModel implements Serializable {

    public String org_id;
    public String org_name;
   public String member_id;


    public OrgModel() {
    }


    boolean isChecked;

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }



}