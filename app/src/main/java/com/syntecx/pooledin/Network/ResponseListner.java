package com.syntecx.pooledin.Network;

import org.json.JSONObject;


public interface ResponseListner {

    public void onSuccess(JSONObject res, String process);
    public void onFailure(String errorMessage, String process);

}