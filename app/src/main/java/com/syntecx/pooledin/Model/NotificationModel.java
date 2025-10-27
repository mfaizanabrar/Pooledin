package com.syntecx.pooledin.Model;

import java.io.Serializable;

/**
 * Created by Faizan.
 */

public class NotificationModel implements Serializable {

    public String notify_id;
    public String notify_user_id;
    public String notify_org_id;
    public String notify_title;
    public String notify_text;
    public String notify_type;
    public String notify_sdt;
    public String prof_name;
    public String prof_image;
    public String notify_status;


    public NotificationModel() {
    }

//    @Override
//    public String toString() {
//        return filePath;
//    }

}