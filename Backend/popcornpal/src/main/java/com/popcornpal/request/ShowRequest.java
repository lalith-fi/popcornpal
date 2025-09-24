package com.popcornpal.request;

import lombok.Data;

import java.sql.Date;
import java.sql.Time;

@Data
public class ShowRequest {

    private Time time;
    private Date date;
    private Long theaterId;
    private Long movieId;
}
