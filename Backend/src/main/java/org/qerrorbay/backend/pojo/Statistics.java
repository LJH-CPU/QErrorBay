package org.qerrorbay.backend.pojo;

import lombok.Data;

import java.util.ArrayList;

@Data
public class Statistics {
   private int errorNumber;
   private int errorCompletion;
   private int todayError;
   private ArrayList<String> fakeData;
}
