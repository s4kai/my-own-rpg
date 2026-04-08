package com.sakai.domain.models.core;

import com.sakai.domain.models.characters.Enemy;
import com.sakai.domain.models.items.Item;

import java.util.List;

public class Localization {
    public String name;
    public String description;
    public List<Item> visibleItems;
    public List<Enemy> enemies;
}
