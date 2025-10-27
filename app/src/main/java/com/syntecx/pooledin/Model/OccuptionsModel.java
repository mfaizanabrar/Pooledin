package com.syntecx.pooledin.Model;

import java.io.Serializable;


/**
 * Created by Faizan.
 */

public class OccuptionsModel implements Serializable {

    public String id;
    public String name;


    public OccuptionsModel() {
    }


    @Override
    public String toString() {
        return name;
    }


}