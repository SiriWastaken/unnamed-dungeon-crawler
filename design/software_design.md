This file will be a very rough but entirely human written idea of what I want for the design of this game, as well as what I'm thinking for tech stack, and what I want to do myself, and what I want AI to help with (not very much, just graphics likely). 

We'll start out in the terminal.

How does one end up winning the game? They need to find a very specific golden chest, where they accept a quest to conquer the mythical [_insert_name_of_non_cliche_creature_to_fight_here]. Each chest will give them a clue, and they also have a map, but it starts out to be complete hyrogliphics, and it needs to be decoded with these clues, which a player will keep in their backapck. 

So, you earn XP by fighting creatures. They start off to be easy to fight, but then they get harder and harder, and you earn more xp. The more XP you have, the better deals you get as you trade with the Trade Master, a mythical owl with all the knowledge of this dungeon, and may try to help you in certain cases, depending on the game mode you select. Trades are defined in their own class.

Functions of the game (this defines the classes):
* Player
  * Fields:
    * Health
    * Backpack items (an ArrayList or LinkedList likely, unless if I want a fixed size, then I'll go with an array for its better performance)
    * XP - The total XP they've earned
* Creatures
* Map
  * Defines how rooms fit together
  
* abstract Chests
* Abstract class because it defines the shape of these chests; you can't create a chest
  * You can create a health chest, a torch chest, or another kind of chest, all of which are defined in their own class files which extend the abstract class
  * Health regen (it's really bad; a player has 256 health and this will give them back 8-16)
  * Torches (to fuel their exploration further)
  * Other items possibly, as we see fit.
* Room generation at random 
  * Fields:
    * Room size (constructor)
    * bool hasTreasure (constructor)
    * bool hasCreature
    * More fields can be added later
  * Minimum number of rooms requirsd, each with a certain number of clues, so it should be possible and the number of clues depends heavily on the game mode. 
* Trades
  * Might be multiple classes
  * Number and type of items (quantity)
  * getXP() to get your XP from the public player object




Classes:
Main.java - The most important class that does nothing. it will call the Game class and will instantiate a Game object.

Game.java - Game manager. Coordinates all of the big classes, such as Chest, Room, and Creature. 

Everything you see above..



How the map decodes: You get a clue written as 1 letter of the alphabet and a number; "a1", "o", "m", and you need to put it in that specific row or column, and you need to figure out which one it is based on the haiku at the back of every single clue paper. Now that I think about this, clue should be its own class because of how important they are, and we should prolly get some File IO for the clues, but with answers stored seperatley or in a .env since this is an open source game and i don't want people to cheat. 

# GAME LOOP AND SAMPLES OF STUFF
Sample Trade:

75 xp
Owl: "You're new to this, clearly. I'll be nice and charge you a bit less for some of my items."
-Owl shows you items such as a health pill or bottle (they're different), a larger backpack, or a tool that can help you assemble the map back.-
Player Options: Walk away, or purchase one with something they have in their inventory. There's no money in this game, you need to trade items to get items. Items will keep changing as your xP increases and as you porgress, so that items are more relevant to waht you need. 

3000xP
Owl: "My friend, good to see you again! I hope the [name_of_creature] wasn't too harsh on you. Here's some items that may be helpful as you progress on your expidition."
-Owl shows you items that are more helpful at great discounts for your friendship; makes the 75xp deal, or any lower xp ones seem ike a ripoff-
Same options as above.

An example clue and haiku:

Encoded clue: A3

Haiku:
Where shadows gather deep,
Three branches guard the old stone,
Beneath roots, secrets sleep.


## TURNS
owl scene:
Owl: "You're new to this, clearly..."
1. Health bottle - free
2. Larger backpack - free
>
Since this is the first trade, you can only pick ONE. 

Rough items.csv
Torch,5,0
Health Pill,10,0
Rope,12,0
Health Bottle,25,0
Lantern,40,250
Larger Backpack,60,250
Iron Sword,80,500
Map Lens,120,1000
Steel Shield,150,1500
Phoenix Feather,300,3000

For a trade, there either needs to be something traded that is equal or greater in value to the first value, or the player needs to have that much xP for it to be something worth less.

You can offer several items at once, but overpaying won't get you anything back in return. 