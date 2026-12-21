package com.holybuckets.ruinmap.config;

import com.holybuckets.ruinmap.Constants;
import net.blay09.mods.balm.api.config.reflection.Comment;
import net.blay09.mods.balm.api.config.reflection.Config;
import net.blay09.mods.balm.api.config.reflection.NestedType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Config(Constants.MOD_ID)
public class RuinMapConfig {

    @Comment("devMode==true logs every structure pool hydration result on server start")
    public boolean devMode = false;

    @Comment("Structures a Common Ruin Map may target, as structure_id=icon_id. Common icon ids are 100-115 on the Easy Maps icon sheet, omit =icon_id to use 100. Minecraft namespace assumed when omitted")
    @NestedType(String.class)
    public List<String> commonStructures = new ArrayList<>(Arrays.asList(
        "minecraft:ruined_portal=101",
        "minecraft:ruined_portal_desert=101",
        "minecraft:ruined_portal_jungle=101",
        "minecraft:ruined_portal_mountain=101",
        "minecraft:ruined_portal_swamp=101",
        "minecraft:ocean_ruin_cold=107",
        "minecraft:ocean_ruin_warm=107"
    ));

    @Comment("Structures a Rare Ruin Map may target, as structure_id=icon_id. Rare icon ids are 200-215, omit =icon_id to use 200")
    @NestedType(String.class)
    public List<String> rareStructures = new ArrayList<>(Arrays.asList(
        "minecraft:desert_pyramid=200",
        "minecraft:jungle_pyramid=200",
        "minecraft:shipwreck=205",
        "hbs_ore_cluster_and_regen:diamond_ore_cluster=203",
        "hbs_ore_cluster_and_regen:emerald_ore_cluster=203",
        "hbs_ore_cluster_and_regen:gold_ore_cluster=203",
        "waystones:waystone=204"
    ));

    @Comment("Structures an Epic Ruin Map may target, as structure_id=icon_id. Epic icon ids are 300-315, omit =icon_id to use 300")
    @NestedType(String.class)
    public List<String> epicStructures = new ArrayList<>(Arrays.asList(
        "minecraft:stronghold=300",
        "minecraft:monument=301",
        "minecraft:trail_ruins=302",
        "minecraft:ancient_city=303",
        "minecraft:mansion=304"
    ));

    @Comment("Structures a Legendary Ruin Map may target, as structure_id=icon_id. Legendary icon ids are 400-415, omit =icon_id to use 400")
    @NestedType(String.class)
    public List<String> legendaryStructures = new ArrayList<>(Arrays.asList(
        "cataclysm:frosted_prison=400",
        "mowziesmobs:wrought_chamber=401"
    ));

}
