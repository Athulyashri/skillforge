package com.skillforge.backend.service;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProgressInsightService {
    public List<String> generateInsights(double firstScore, double latestScore, double easyAvg, double diffAvg, List<String> improvingTopics) {
        List<String> insights = new ArrayList<>();

        if (latestScore > firstScore) {
            insights.add("Your performance has improved since your first quiz.");
        } else if (latestScore < firstScore) {
            insights.add("Your recent performance has dropped. Review your weak topics.");
        } else {
            insights.add("Your performance is stable. Keep practicing to improve.");
        }

        if (diffAvg < easyAvg - 20) {
            insights.add("You are performing significantly better on easier questions. Practice more difficult questions.");
        }

        for (String t : improvingTopics) {
            insights.add("Your performance in " + t + " is improving.");
        }

        return insights;
    }
}
