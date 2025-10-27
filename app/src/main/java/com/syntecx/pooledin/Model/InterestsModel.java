package com.syntecx.pooledin.Model;

import java.io.Serializable;


/**
 * Created by Faizan.
 */

public class InterestsModel implements Serializable {

    public String id;
    public String name;



    public InterestsModel() {
    }

    @Override
    public String toString() {
        return name;
    }


}