package com.JDevRohanY.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BaseModel {
    String id;
    Date createdAt;
    Date updateAt;
}