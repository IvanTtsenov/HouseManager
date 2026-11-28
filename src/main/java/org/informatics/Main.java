package org.informatics;

import org.hibernate.Session;
import org.informatics.config.SessionFactoryUtil;

public class Main {
    public static void main(String[] args) {
        Session session = SessionFactoryUtil.getSessionFactory().openSession();
    }
}