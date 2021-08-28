package com.vehiclecost.vehiclecost.utilities;

public class ConfigUtility {

    public ConfigUtility() {
        throw new IllegalStateException("ConfigUtility class");
    }

//    public static final String  BASE_URL="http://ts-load-balancer-first-1221259359.us-east-2.elb.amazonaws.com";
    public static final String  BASE_URL="http://ec2-3-109-164-191.ap-south-1.compute.amazonaws.com/";

//    public static final String  DETAILS_URL="http://ts-load-balancer-first-1221259359.us-east-2.elb.amazonaws.com/ts/brand/model/detail/";
    public static final String  DETAILS_URL=BASE_URL+"/ts/brand/model/detail/";


}
