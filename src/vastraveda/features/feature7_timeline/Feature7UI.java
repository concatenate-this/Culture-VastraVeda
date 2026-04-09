package vastraveda.features.feature7_timeline;

import vastraveda.core.utils.BaseUI;
import vastraveda.core.utils.Feature;
import vastraveda.core.models.ClothingItem;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Feature7UI extends BaseUI implements Feature {
    private final Feature7Service service = new Feature7Service();
    private final JPanel timelinePanel = new JPanel();

    public Feature7UI() {
        super("Historical Timeline");
        buildUI();
    }

    @Override
    public void render() {
        setVisible(true);
    }

    private void buildUI() {
        setLayout(new BorderLayout());
        add(createHeader("📜 Historical Timeline", "Evolution of Indian Clothing"), BorderLayout.NORTH);

        //ERA SELECTOR
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(COLOR_BG_DARK);
        sidebar.setPreferredSize(new Dimension(200, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        //main timeline
        timelinePanel.setLayout(new BoxLayout(timelinePanel, BoxLayout.Y_AXIS));
        timelinePanel.setBackground(COLOR_BG);
        JScrollPane scrollPane = new JScrollPane(timelinePanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        String[][] eras = service.getEras();
        for (String[] era : eras) {
            //sidebar navigation
            JButton eraBtn = createStyledButton(era[0].split(" ")[0], COLOR_SECONDARY, COLOR_TEXT_LIGHT);
            eraBtn.setMaximumSize(new Dimension(180, 40));
            eraBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            sidebar.add(eraBtn);
            sidebar.add(Box.createRigidArea(new Dimension(0, 10)));

            //timeline card
            JPanel eraCard = createEraCard(era);
            timelinePanel.add(eraCard);
            timelinePanel.add(Box.createRigidArea(new Dimension(0, 30)));

            //jump
            eraBtn.addActionListener(e -> {
                Rectangle rect = eraCard.getBounds();
                scrollPane.getViewport().scrollRectToVisible(rect);
            });
        }

        add(sidebar, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createEraCard(String[] data) {
        Color eraColor = Color.decode(data[3]);
        JPanel card = createCard();
        card.setLayout(new BorderLayout(15, 10));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 5, 0, 0, eraColor),
            BorderFactory.createEmptyBorder(10, 20, 10, 10)
        ));
        String html = String.format(
            "<html><b style='font-size:16px; color:%s;'>%s</b><br/>" +
            "<i style='color:gray;'>%s</i><br/><p style='width:450px;'>%s</p></html>",
            data[3], data[0], data[1], data[2]
        );
        card.add(new JLabel(html), BorderLayout.CENTER);

        //linked items row
        JPanel itemsRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        itemsRow.setOpaque(false);
        //pass the era name
        List<ClothingItem> matches = service.getItemsForEra(data[0]);
        for (ClothingItem item : matches) {
            itemsRow.add(new JLabel(item.getImageIcon() + " " + item.getName()));
        }
        card.add(itemsRow, BorderLayout.SOUTH);
        return card;
    }
}
