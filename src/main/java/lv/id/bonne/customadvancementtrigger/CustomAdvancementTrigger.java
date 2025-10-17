package lv.id.bonne.customadvancementtrigger;


import org.bukkit.Bukkit;
import org.bukkit.advancement.Advancement;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

import lv.id.bonne.customadvancementtrigger.animalpens.AnimalPenEvents;


public final class CustomAdvancementTrigger extends JavaPlugin
{

    @Override
    public void onEnable()
    {
        List<Advancement> animalPenAdvancements = new ArrayList<>();

        Bukkit.advancementIterator().forEachRemaining(advancement ->
        {
            if (advancement.getCriteria().stream().anyMatch(criteria -> criteria.startsWith("animal_pen")))
            {
                animalPenAdvancements.add(advancement);
            }
        });

        // Plugin startup logic
        this.getServer().getPluginManager().registerEvents(new AnimalPenEvents(animalPenAdvancements), this);
    }


    @Override
    public void onDisable()
    {
        // Plugin shutdown logic
    }
}
