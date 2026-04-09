package vastraveda.features.feature4_calendar;

import java.util.ArrayList;
import java.util.List;

public class Feature4Service {
    //{Festival Name, Month, Region, Description, Occasion Tag, Season}
    private final List<String[]> festivalData = new ArrayList<>();

    public Feature4Service() {
        //winter
        festivalData.add(new String[]{"Makar Sankranti", "January", "Pan-India", "Harvest festival marked by kite flying.", "Festival", "Winter"});
        festivalData.add(new String[]{"Pongal", "January", "Tamil Nadu", "Four-day harvest festival with traditional cooking.", "Festival", "Winter"});
        festivalData.add(new String[]{"Lohri", "January", "Punjab", "Winter folk festival celebrated with bonfires.", "Festival", "Winter"});
        festivalData.add(new String[]{"Christmas", "December", "Goa", "Celebrating the birth of Jesus with carols and feasts.", "Festival", "Winter"});

        //spring
        festivalData.add(new String[]{"Holi", "March", "North India", "The festival of colors marking the arrival of spring.", "Festival", "Spring"});
        festivalData.add(new String[]{"Baisakhi", "April", "Punjab", "Sikh New Year and spring harvest festival.", "Festival", "Spring"});

        //summer
        festivalData.add(new String[]{"Eid ul-Fitr", "Varies", "Pan-India", "Breaking of the fast with festive prayers and meals.", "Festival", "Summer"});
        festivalData.add(new String[]{"Onam", "August", "Kerala", "Annual harvest festival with boat races and floral carpets.", "Festival", "Summer"});

        //autumn
        festivalData.add(new String[]{"Navratri", "October", "Gujarat", "Nine nights of dance and worshiping the goddess.", "Festival", "Autumn"});
        festivalData.add(new String[]{"Diwali", "October", "Pan-India", "The festival of lights celebrating victory over darkness.", "Festival", "Autumn"});
        festivalData.add(new String[]{"Durga Puja", "October", "West Bengal", "Celebration of Goddess Durga's victory over Mahishasura.", "Festival", "Autumn"});
        festivalData.add(new String[]{"Pushkar Mela", "November", "Rajasthan", "Famous annual livestock fair and cultural fete.", "Festival", "Autumn"});
    }

    public List<String[]> getFestivalsBySeason(String season) {
        List<String[]> filtered = new ArrayList<>();
        for (String[] festival : festivalData) {
            if (festival[5].equalsIgnoreCase(season)) {
                filtered.add(festival);
            }
        }
        return filtered;
    }
}
