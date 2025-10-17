//
// Created by BONNe
// Copyright - 2025
//


package lv.id.bonne.customadvancementtrigger.animalpens;


import org.bukkit.advancement.Advancement;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import lv.id.bonne.animalpenpaper.events.block.AnimalBlockInteractEvent;


/**
 * This class listens for animal pen plugin events.
 */
public class AnimalPenEvents implements Listener
{
    public AnimalPenEvents(List<Advancement> advancementList)
    {
        // If you want to be very advanced, you can split advancement list into maps, based on criteria
        // for even faster processing.
        this.advancementList = advancementList;
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onEntityCatch(AnimalBlockInteractEvent event)
    {
        long animalCount = event.animalCount();

        this.advancementList.forEach(advancement ->
        {
            // Find advancement with specific criteria
            advancement.getCriteria().forEach(criteria ->
            {
                if (!criteria.startsWith("animal_pen"))
                {
                    // We only want to test custom criteria
                    return;
                }

                // Tries to find `size_<number>` inside criteria name
                Pattern pattern = Pattern.compile("size_(\\d+)");
                Matcher matcher = pattern.matcher(criteria);

                if (matcher.find())
                {
                    // If it exists, then we have our custom advancement criteria.
                    int size = Integer.parseInt(matcher.group(1));

                    if (size <= animalCount)
                    {
                        // this grants advancement criteria to player.
                        event.player().getAdvancementProgress(advancement).awardCriteria(criteria);
                    }
                }
            });
        });
    }


    /**
     * List of advancements that relates to animal pen.
     */
    private final List<Advancement> advancementList;
}
