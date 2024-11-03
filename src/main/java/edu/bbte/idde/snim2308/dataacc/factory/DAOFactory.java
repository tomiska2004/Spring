//package edu.bbte.idde.snim2308.dataacc.factory;
//
//import edu.bbte.idde.snim2308.dataacc.EventDAO;
//
//import java.util.Locale;
//
//public abstract class DAOFactory {
//    public abstract EventDAO createEventDAO();
//
//    public static DAOFactory getInstance(String type) {
//        String lowerCaseType = type.toLowerCase(Locale.ENGLISH);
//
//        return switch (lowerCaseType) {
//            case "jdbc" -> new JDBC4DAOFactory();
//            case "inmemory" -> new InMemoryDAOFactory();
//            default -> throw new IllegalArgumentException("Unsupported DAO type: " + type);
//        };
//    }
//}

package edu.bbte.idde.snim2308.dataacc.factory;

import edu.bbte.idde.snim2308.dataacc.EventDAO;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class DAOFactory {
    private static final Map<String, DAOFactory> factories = new ConcurrentHashMap<>();

    public abstract EventDAO createEventDAO();


    public static DAOFactory getInstance(String type) {
        String lowerCaseType = type.toLowerCase(Locale.ENGLISH);
        return factories.computeIfAbsent(lowerCaseType, k -> {
            return switch (k) {
                case "jdbc" -> new JDBC4DAOFactory();
                case "inmemory" -> new InMemoryDAOFactory();
                default -> throw new IllegalArgumentException("Unsupported DAO type: " + type);
            };
        });
    }
}