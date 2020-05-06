package com.vehiclecost.vehiclecost.utilities;

public class ConfigUtility {

    public ConfigUtility() {
        throw new IllegalStateException("ConfigUtility class");
    }

//    public static final String  BASE_URL="http://ts-load-balancer-first-1221259359.us-east-2.elb.amazonaws.com";
    public static final String  BASE_URL="http://ts-load-balancer-206716614.ap-south-1.elb.amazonaws.com";

//    public static final String  DETAILS_URL="http://ts-load-balancer-first-1221259359.us-east-2.elb.amazonaws.com/ts/brand/model/detail/";
    public static final String  DETAILS_URL=BASE_URL+"/ts/brand/model/detail/";


}
