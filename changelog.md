------------------------------------------------------
Version 26.4-r1
------------------------------------------------------
- update to 26.4

------------------------------------------------------
Version 26.3-r3
------------------------------------------------------
- fix triple toothed snake and tainted blood crystal having broken names when they have effects

------------------------------------------------------
Version 26.3-r2
------------------------------------------------------
- brewing recipes are now in the lost_relics namespace

------------------------------------------------------
Version 26.3-r1
------------------------------------------------------
- update to 26.3

------------------------------------------------------
Version 26.2-r6
------------------------------------------------------
- fix tainted potions having an untranslated name

------------------------------------------------------
Version 26.2-r5
------------------------------------------------------
- fix https://github.com/MoriyaShiine/lost-relics/issues/6

------------------------------------------------------
Version 26.2-r4
------------------------------------------------------
- fix altar item rendering being laggy

------------------------------------------------------
Version 26.2-r3
------------------------------------------------------
- port to Trinkets instead of Ohmega
  - **please make sure to unequip any currently equipped trinkets if you are uninstalling Ohmega as well to avoid item deletion!**
  - turquoise eye uses the face slot
  - cursed amulet and smoking mirror use the necklace slot
- smoking mirror now has twice as long of a cooldown
- turquoise eye now allows mobs to see you through walls

------------------------------------------------------
Version 26.2-r2
------------------------------------------------------
- **This update changes the mod id! Please respawn any relics or altars that are lost in the update.**
- compile against latest strawberrylib
- fix persistent cooldowns being buggy between world loads

------------------------------------------------------
Version 26.1-r8
------------------------------------------------------
- fix persistent cooldowns being buggy between world loads

------------------------------------------------------
Version 26.1-r7
------------------------------------------------------
- **This update changes the mod id! Please respawn any relics or altars that are lost in the update.**
- compile against latest strawberrylib

------------------------------------------------------
Version 26.2-r1
------------------------------------------------------
- update to 26.2

------------------------------------------------------
Version 26.1-r6
------------------------------------------------------
- depend specifically on the ohmega 1.6 beta
- add [Nycto](https://modrinth.com/mod/nycto) integration
  - vampires can no longer wear cursed amulets
  - players wearing cursed amulets have no blood

------------------------------------------------------
Version 26.1-r5
------------------------------------------------------
- jungle pyramids now always replace the hallway chest with an altar instead of both of the chests having a 50% chance of being replaced

------------------------------------------------------
Version 26.1-r4
------------------------------------------------------
- fix various translation issues

------------------------------------------------------
Version 26.1-r3
------------------------------------------------------
### This update changes the mod id from lostrelics to lost-relics. Please make a backup of your world and give yourself any items you had prior to the switch!
- update mod id
- update to ohmega 1.6.0-beta.5
- accessories now render on entities wearing them
- fix triple toothed snake not hurting its user when pvp is off
- fix relic skeleton model being applied when it shouldn't be sometimes

------------------------------------------------------
Version 26.1-r2
------------------------------------------------------
- update to new ohmega 1.6.0-beta.2

------------------------------------------------------
Version 26.1-r1
------------------------------------------------------
- update to 26.1

------------------------------------------------------
Version 1.21.11-r3
------------------------------------------------------
- relics can now be equipped with right click if their main right click function isn't called
- mirror demons now only copy their target's equipment if the target is a player, otherwise they copy their owner's equipment
- fix various relic skeleton model issues, and the skeleton model is no longer optional

------------------------------------------------------
Version 1.21.11-r2
------------------------------------------------------
- cursed amulet now removes applicable effects when equipped
- update to new fabric api and ohmega

------------------------------------------------------
Version 1.21.11-r1
------------------------------------------------------
- update to 1.21.11
- merge https://github.com/MoriyaShiine/lost-relics/pull/4
- completely rewrote the mod
  - depends on Ohmega instead of Trinkets
  - rebalanced all existing relics
  - added downsides for smoking mirror and turquoise eye
  - added turquoise eye treasure sense ability

------------------------------------------------------
Version 1.21-r1
------------------------------------------------------
- update to 1.21
- merge https://github.com/MoriyaShiine/lost-relics/pull/3

------------------------------------------------------
Version 1.20.6-r1
------------------------------------------------------
- update to 1.20.6
- relics now spawn on altars instead of in chests, and can be exchanged by inserting a relic into an altar with a preexisting relic. altars have a 25% chance of replacing jungle pyramid chests
