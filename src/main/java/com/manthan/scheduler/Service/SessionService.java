package com.manthan.scheduler.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.manthan.scheduler.Models.Session;

import java.io.File;
import java.io.IOException;

public class SessionService {
    private final File file = new File("src/main/java/com/manthan/scheduler/data/Session.json");
    ObjectMapper mapper = new ObjectMapper();

    public Session loadSession() throws IOException {
        return mapper.readValue(file, Session.class);
    }

    public void saveSession(Session session) throws IOException {
        mapper.writeValue(file, session);
    }


}
