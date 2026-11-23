import java.util.ArrayList;
import java.util.List;

public class RecommendationManager {

    private List<Recommendation>
            recommendations =
            new ArrayList<>();

    public void addRecommendation(
            Recommendation recommendation) {

        recommendations.add(
                recommendation
        );
    }

    public List<Recommendation>
    getRecommendations() {

        return recommendations;
    }

    public Recommendation getRecommendation(
            int index) {

        if(index >= 0
                && index <
                recommendations.size()) {

            return recommendations.get(
                    index
            );
        }

        return null;
    }
}
