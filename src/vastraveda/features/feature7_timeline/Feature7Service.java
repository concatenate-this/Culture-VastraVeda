package vastraveda.features.feature7_timeline;

import vastraveda.core.data.DataStore;
import vastraveda.core.models.ClothingItem;
import java.util.ArrayList;
import java.util.List;

public class Feature7Service {

    public String[][] getEras() {
        return new String[][] {
            {"Ancient / Vedic", "3000 BCE – 600 CE", "Unstitched draped garments; cotton cultivation in Indus Valley.", "#4CAF50"},
            {"Classical", "600 CE – 1200 CE", "Regional styles emerge; silk weaving begins.", "#2196F3"},
            {"Mughal Era", "1526 – 1857", "Stitched garments introduced; zari/brocade flourishes; Banarasi silk.", "#9C27B0"},
            {"Colonial Period", "1858 – 1947", "Western influence; Khadi movement; fusion styles.", "#FF9800"},
            {"Post-Independence", "1947 – 1990", "National dress identity; handloom promotion.", "#F44336"},
            {"Modern Era", "1990 – Present", "Designer fusion; global Indian fashion; bridal couture.", "#00BCD4"}
        };
    }

    public List<ClothingItem> getItemsForEra(String eraKeyword) {
        List<ClothingItem> result = new ArrayList<>();
        //extracting keywords
        String key = eraKeyword.split(" ")[0].toLowerCase();
        for (ClothingItem item : DataStore.getAllItems()) {
            if (item.getEra().toLowerCase().contains(key)) {
                result.add(item);
            }
        }
        return result;
    }
}
