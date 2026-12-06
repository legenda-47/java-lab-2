import java.util.ArrayList;
import java.util.List;

public class City {
    private final String name;
    private final List<Route> routes = new ArrayList<>();

    public City(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Route> getRoutes() {
        return routes;
    }

    public void addRoute(City destination, int cost) {
        routes.add(new Route(destination, cost));
    }

    @Override
    public String toString() {
        if (routes.isEmpty()) {
            return name + ": нет путей";
        }

        StringBuilder result = new StringBuilder(name).append(": ");

        for (int i = 0; i < routes.size(); i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append(routes.get(i));
        }

        return result.toString();
    }
}