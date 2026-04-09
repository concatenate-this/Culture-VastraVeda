package vastraveda.features.feature4_calendar;

import vastraveda.core.utils.BaseUI;
import vastraveda.core.utils.Feature;
import vastraveda.core.data.DataStore;
import vastraveda.core.utils.FilterUtils;
import vastraveda.core.models.ClothingItem;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Feature4UI extends BaseUI implements Feature {
    private final Feature4Service service = new Feature4Service();

    public Feature4UI() {
        super("Festival Calendar");
        buildUI();
    }

    @Override
    public void render() {
        //entry point
        setVisible(true);
    }

    private void buildUI() {
        setLayout(new BorderLayout());
        //header
        add(createHeader("🗓 Festival Calendar", "Traditional Indian attire for every season"), BorderLayout.NORTH);

        //seasonal tabs
        JTabbedPane seasonTabs = new JTabbedPane();
        seasonTabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        seasonTabs.setBackground(COLOR_BG);

        //tabs for each season
        seasonTabs.addTab("Spring", createSeasonPanel("Spring"));
        seasonTabs.addTab("Summer", createSeasonPanel("Summer"));
        seasonTabs.addTab("Autumn", createSeasonPanel("Autumn"));
        seasonTabs.addTab("Winter", createSeasonPanel("Winter"));

        add(seasonTabs, BorderLayout.CENTER);
    }

    private JPanel createSeasonPanel(String season) {
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(COLOR_BG);

        //festival entries
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(COLOR_BG);
        listPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        //fetch hardcoded data from Service
        List<String[]> festivals = service.getFestivalsBySeason(season);
        if (festivals.isEmpty()) {
            listPanel.add(new JLabel("No major festivals documented for this season yet."));
        } else {
            for (String[] festival : festivals) {
                listPanel.add(createFestivalCard(festival));
                listPanel.add(Box.createRigidArea(new Dimension(0, 20)));
            }
        }

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        container.add(scroll, BorderLayout.CENTER);
        return container;
    }

    private JPanel createFestivalCard(String[] data) {
        //{Name, Month, Region, Description, Occasion, Season}
        JPanel card = createCard();
        card.setLayout(new BorderLayout(20, 10));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        //info
        String labelText = String.format(
            "<html><div style='padding:5px;'><b style='font-size:14px; color:#8B4513;'>%s</b> (%s)<br/>" +
            "<i style='color:#D4A017;'>Region: %s</i><br/><p style='width:250px;'>%s</p></div></html>",
            data[0], data[1], data[2], data[3]
        );
        card.add(new JLabel(labelText), BorderLayout.WEST);

        //clothing
        JPanel clothesPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        clothesPanel.setOpaque(false);
        //filter existing DataStore items by the festival's region
        List<ClothingItem> matches = FilterUtils.filterByRegion(data[2]);
        for (int i = 0; i < Math.min(matches.size(), 3); i++) {
            ClothingItem item = matches.get(i);
            JLabel icon = new JLabel(item.getImageIcon());
            icon.setToolTipText(item.getName() + " - " + item.getFabricType());
            clothesPanel.add(icon);
        }

        card.add(clothesPanel, BorderLayout.CENTER);
        return card;
    }
}
