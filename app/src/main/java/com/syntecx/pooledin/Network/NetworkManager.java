package com.syntecx.pooledin.Network;

import android.app.Activity;
import android.content.Context;
import android.util.Log;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.syntecx.pooledin.Utils.Utilss;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;


public class NetworkManager {

    private String process;
    private Activity act;
    private Context context;
    private ResponseListner volleyJsonRespondsListener;
    private String networkurl;
    private JSONObject data = null;
    private Map parameters;
    String token = "";

    boolean internet = false;


    public NetworkManager(Activity act, ResponseListner RespondsListener, String process, String netnetworkUrl, Map param, String token) {
        this.act = act;
        this.volleyJsonRespondsListener = RespondsListener;
        this.process = process;
        this.networkurl = netnetworkUrl;
        this.parameters = param;
        this.token = token;

        Log.e("apiCall", token + networkurl + param);

        if (Utilss.IsInternetAvailable(act)) {
            internet = false;

            if (token.equals("")) {
                sendRequest();
            } else {
                sendTokenRequest();
            }

        } else {
            internet = true;

            Utilss.showNoInternetDialog(act);
        }
    }


    private void sendRequest() {

        if (Utilss.IsInternetAvailable(act)) {
            StringRequest postRequest = new StringRequest(Request.Method.POST, networkurl,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            JSONObject jsonResponse = null;
                            try {
                                jsonResponse = new JSONObject(response);
                                volleyJsonRespondsListener.onSuccess(jsonResponse, process);
                            } catch (JSONException e) {
                                e.printStackTrace();
                                volleyJsonRespondsListener.onFailure(e.toString(), process);
                            }
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError volleyError) {

                            String message = null;
                            if (volleyError instanceof NetworkError) {
                                message = "No or poor internet connection";
                                volleyJsonRespondsListener.onFailure(message, process);
                            } else if (volleyError instanceof ServerError) {
                                message = "The server could not be found. Please try again after some time";
                                volleyJsonRespondsListener.onFailure(message, process);
                            } else if (volleyError instanceof AuthFailureError) {
                                message = "No or poor internet connection";
                                volleyJsonRespondsListener.onFailure(message, process);
                            } else if (volleyError instanceof ParseError) {
                                message = "Parsing error. Please try again after some time";
                                volleyJsonRespondsListener.onFailure(message, process);
                            } else if (volleyError instanceof NoConnectionError) {
                                message = "No or poor internet connection";
                                volleyJsonRespondsListener.onFailure(message, process);
                            } else if (volleyError instanceof TimeoutError) {
                                message = "Connection Timeout.No or poor internet connection";
                                volleyJsonRespondsListener.onFailure(message, process);
                            }
                        }
                    }
            ) {
                @Override
                protected Map<String, String> getParams() {
                    return parameters;
                }

            };
            Volley.newRequestQueue(act).add(postRequest);
        } else {
            Utilss.showNoInternetDialog(act);

        }
    }


    private void sendTokenRequest() {

        if (Utilss.IsInternetAvailable(act)) {
            StringRequest postTokRequest = new StringRequest(Request.Method.POST, networkurl,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            JSONObject jsonResponse = null;
                            try {
                                jsonResponse = new JSONObject(response);
                                volleyJsonRespondsListener.onSuccess(jsonResponse, process);
                            } catch (JSONException e) {
                                e.printStackTrace();
                                volleyJsonRespondsListener.onFailure(e.toString(), process);
                            }
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            String message = null;
                            if (error instanceof NetworkError) {
                                message = "No or poor internet connection";
                                volleyJsonRespondsListener.onFailure(message, process);
                            } else if (error instanceof ServerError) {
                                message = "The server could not be found. Please try again after some time";
                                volleyJsonRespondsListener.onFailure(message, process);
                            } else if (error instanceof AuthFailureError) {
                                message = "No or poor internet connection";
                                volleyJsonRespondsListener.onFailure(message, process);
                            } else if (error instanceof ParseError) {
                                message = "Parsing error.Please try again after some time";
                                volleyJsonRespondsListener.onFailure(message, process);
                            } else if (error instanceof NoConnectionError) {
                                message = "No or poor internet connection";
                                volleyJsonRespondsListener.onFailure(message, process);
                            } else if (error instanceof TimeoutError) {
                                message = "Connection Timeout. No or poor internet connection";
                                volleyJsonRespondsListener.onFailure(message, process);
                            }

                        }
                    }
            ) {
                @Override
                protected Map<String, String> getParams() {
                    return parameters;
                }


                public Map getHeaders() {
                    Map<String, String> params = new HashMap<String, String>();

                    params.put("Content-Type", "application/x-www-form-urlencoded");
                    params.put("x-access-token", token);

                    return params;
                }
            };

            postTokRequest.setRetryPolicy(new DefaultRetryPolicy(
                    20000,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

            Volley.newRequestQueue(act).add(postTokRequest);
        } else {
            Utilss.showNoInternetDialog(act);
        }
    }


}