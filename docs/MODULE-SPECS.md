# Module specs extracted from staged Mochi/Anubis module sources

Generated from docs/porting/** by fetch-sources workflow. Use with docs/SOURCE-INVENTORY.md.


## docs/porting/mochi/AimAssistModule.java (24835 bytes, 683 lines)
- class: AimAssistModule extends Module
- super-name: 'Aim Assist' args-tail: , "Glides your crosshair toward your target.", ModuleCategory.COMBAT
  setting: private final BooleanSetting targetModeSetting;
  setting: private final DoubleSetting predictionTimeMsSetting;
  setting: private final DoubleSetting randomnessSetting;
  setting: private final BooleanSetting onlyWeaponSetting;
  setting: private final BooleanSetting visibleOnlySetting;
  setting: private final DoubleSetting hitboxPaddingSetting;
  setting: private final BooleanSetting playersOnlySetting;
  setting: private final DoubleSetting switchDelayMsSetting;
  setting: private final DoubleSetting fOVSetting;
  setting: private final DoubleSetting distanceSetting;
  setting: private final DoubleSetting strengthSetting;
  setting: private final BooleanSetting booleanSetting;
  setting: private final DoubleSetting smoothingSetting;
  setting: private final BooleanSetting predictionSetting;
  setting: private final BooleanSetting silentAimSetting;
  setting: private final BooleanSetting verticalRotationSetting;
  setting: public static DoubleSetting getFOVSetting(AimAssistModule aimAssistModule) {
  setting: public static BooleanSetting getBooleanSetting(AimAssistModule aimAssistModule) {
  setting: public static BooleanSetting getTargetModeSetting(AimAssistModule aimAssistModule) {
  setting: public static DoubleSetting getPredictionTimeMsSetting(AimAssistModule aimAssistModule) {
  setting: this.strengthSetting = new DoubleSetting("Strength", 0.0, (40.0), 5.0, (1.0));
  setting: this.smoothingSetting = new DoubleSetting("Smoothing", (0.0), 100.0, 60.0, (1.0));
  setting: this.randomnessSetting = new DoubleSetting("Randomness", (1.0), (100.0), 35.0, (1.0));
  setting: this.predictionSetting = new BooleanSetting("Prediction", true);
  setting: this.predictionTimeMsSetting = new DoubleSetting("Prediction Time (ms)", (0.0), 300.0, (120.0), (5.0));
  setting: this.stopModeSetting = new ChoiceSetting("Stop Mode", "Hitbox Edge", stringArray);
  setting: this.aimPointSetting = new ChoiceSetting("Aim Point", "Center", "Head", "Center", "Legs");
  setting: this.hitboxPaddingSetting = new DoubleSetting("Hitbox Padding", ((-0.5)), 0.0, 0.0, (0.01));
  setting: this.distanceSetting = new DoubleSetting("Distance", 3.0, (8.0), (4.5), 0.1);
  setting: this.fOVSetting = new DoubleSetting("FOV", (10.0), (180.0), 90.0, (1.0));
  setting: this.verticalRotationSetting = new BooleanSetting("Vertical rotation", false);
  setting: this.silentAimSetting = new BooleanSetting("Silent aim", false);
  setting: this.visibleOnlySetting = new BooleanSetting("Visible Only", true);
  setting: this.switchDelayMsSetting = new DoubleSetting("Switch Delay (ms)", (0.0), (1000.0), 200.0, (1.0));
  setting: this.playersOnlySetting = new BooleanSetting("Players Only", true);
  setting: this.onlyWeaponSetting = new BooleanSetting("Only Weapon", true);
  setting: this.targetModeSetting = new BooleanSetting("Target Mode", false);
  setting: public static BooleanSetting getVerticalRotationSetting(AimAssistModule aimAssistModule) {
  setting: public static DoubleSetting getStrengthSetting(AimAssistModule aimAssistModule) {
  setting: public static DoubleSetting getRandomnessSetting(AimAssistModule aimAssistModule) {
  setting: public static DoubleSetting getSwitchDelayMsSetting(AimAssistModule aimAssistModule) {
- hooks: onDisable

## docs/porting/mochi/AnchorModule.java (32034 bytes, 1017 lines)
- class: AnchorModule extends Module
  setting: protected final DoubleSetting fillDelayMsSetting;
  setting: protected final DoubleSetting explodeDelayMsSetting;
  setting: protected final BooleanSetting swapBackSetting;
  setting: protected final BooleanSetting onlyOwnAnchorsSetting;
  setting: protected final BooleanSetting useTotemSetting = new BooleanSetting("Use Totem", true);
  setting: public static BooleanSetting getUseTotemSetting(AnchorModule anchorModule) {
  setting: this.onlyOwnAnchorsSetting = new BooleanSetting("Only Own Anchors", true);
  setting: this.swapBackSetting = new BooleanSetting("Swap Back", true);
  setting: this.fillDelayMsSetting = new DoubleSetting("Fill Delay (ms)", 0.0, 500.0, doubleValue, 1.0);
  setting: this.explodeDelayMsSetting = new DoubleSetting("Explode Delay (ms)", 0.0, 500.0, doubleValue, (1.0));
  setting: public static DoubleSetting getFillDelayMsSetting(AnchorModule anchorModule) {
  setting: public static DoubleSetting getExplodeDelayMsSetting(AnchorModule anchorModule) {
- hooks: onDisable, onEnable

## docs/porting/mochi/AntiDebuffModule.java (965 bytes, 32 lines)
- class: AntiDebuffModule extends Module
- super-name: 'Anti Debuff' args-tail: , "Removes blindness darkness and nausea visuals.", ModuleCategory.RENDER

## docs/porting/mochi/AntiMissModule.java (1695 bytes, 61 lines)
- class: AntiMissModule extends Module
- super-name: 'Anti Miss' args-tail: , "Doesn't let you click if it isn't on a target.", -1, ModuleCategory.COMBAT

## docs/porting/mochi/ArmorModule.java (10910 bytes, 232 lines)
- class: ArmorModule extends Module
- super-name: 'Armor' args-tail: , "Worn armour and offhand with durability", -1, ModuleCategory.RENDER
  setting: private final DoubleSetting paddingSetting;
  setting: private final BooleanSetting percentageSetting;
  setting: private final BooleanSetting shadowSetting;
  setting: private final BooleanSetting offhandSetting;
  setting: private final DoubleSetting sizeSetting;
  setting: private final BooleanSetting camoSetting;
  setting: private final BooleanSetting durabilitySetting;
  setting: private final DoubleSetting bGAlphaSetting;
  setting: private final BooleanSetting emptySlotsSetting;
  setting: private final ChoiceSetting layoutSetting = new ChoiceSetting("Layout", "Horizontal", "Horizontal", "Vertical");
  setting: this.durabilitySetting = new BooleanSetting("Durability", true);
  setting: this.percentageSetting = new BooleanSetting("Percentage", true);
  setting: this.offhandSetting = new BooleanSetting("Offhand", true);
  setting: this.emptySlotsSetting = new BooleanSetting("Empty Slots", false);
  setting: this.sizeSetting = new DoubleSetting("Size", 6.0, 24.0, 11.0, 0.5);
  setting: this.paddingSetting = new DoubleSetting("Padding", 2.0, 14.0, 8.0, 1.0);
  setting: this.bGAlphaSetting = new DoubleSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);
  setting: this.shadowSetting = new BooleanSetting("Shadow", true);
  setting: this.camoSetting = new BooleanSetting("Camo", false);

## docs/porting/mochi/ArrayListModule.java (12519 bytes, 264 lines)
- class: ArrayListModule extends Module
- super-name: 'Array List' args-tail: , "Displays enabled modules", -1, ModuleCategory.RENDER
  setting: private final ChoiceSetting sortSetting = new ChoiceSetting("Sort", "Length", "Length", "Alphabetical");
  setting: private final DoubleSetting fontSizeSetting;
  setting: private final ColorSetting customColorSetting;
  setting: private final DoubleSetting cornerRadiusSetting;
  setting: private final ChoiceSetting styleSetting = new ChoiceSetting("Style", "Glass", "Flat", "Strip", "Glass");
  setting: private final BooleanSetting accentBarSetting;
  setting: private final BooleanSetting animationsSetting;
  setting: private final BooleanSetting camoSetting;
  setting: private final BooleanSetting backgroundSetting;
  setting: private final StringSetting hiddenSetting;
  setting: private final BooleanSetting showValueSetting;
  setting: private final DoubleSetting paddingSetting;
  setting: private final DoubleSetting bGAlphaSetting;
  setting: private final BooleanSetting shadowSetting;
  setting: if (setting instanceof DoubleSetting var4) {
  setting: this.fontSizeSetting = new DoubleSetting("Font Size", 8.0, 24.0, 14.0, 1.0);
  setting: this.paddingSetting = new DoubleSetting("Padding", 2.0, 14.0, 8.0, 1.0);
  setting: this.backgroundSetting = new BooleanSetting("Background", true);
  setting: this.bGAlphaSetting = new DoubleSetting("BG Alpha", 0.0, 255.0, 163.0, 5.0);
  setting: this.cornerRadiusSetting = new DoubleSetting("Corner Radius", 0.0, 12.0, 8.0, 1.0);
  setting: this.shadowSetting = new BooleanSetting("Shadow", false);
  setting: this.accentBarSetting = new BooleanSetting("Accent Bar", true);
  setting: this.showValueSetting = new BooleanSetting("Show Value", true);
  setting: this.colorModeSetting = new ChoiceSetting("Color Mode", "Theme", "Theme", "Custom");
  setting: this.customColorSetting = new ColorSetting("Custom Color", new Color(193, 124, 255));
  setting: this.hiddenSetting = new StringSetting("Hidden", "");
  setting: this.animationsSetting = new BooleanSetting("Animations", true);
  setting: this.camoSetting = new BooleanSetting("Camo", false);

## docs/porting/mochi/AutoAnchorModule.java (1323 bytes, 44 lines)
- class: AutoAnchorModule extends AnchorModule
- super-name: 'Auto Anchor' args-tail: , "Automatically fills and explodes anchors."
  setting: private final DoubleSetting aimSpeedSetting;
  setting: private final BooleanSetting aimSetting = new BooleanSetting("Aim", true);
  setting: private final BooleanSetting silentAimSetting;
  setting: this.aimSpeedSetting = new DoubleSetting("Aim Speed", 1.0, 50.0, 10.0, 1.0);
  setting: this.silentAimSetting = new BooleanSetting("Silent Aim", false);
  setting: public static DoubleSetting getAimSpeedSetting(AutoAnchorModule autoAnchorModule) {

## docs/porting/mochi/AutoCartRefillModule.java (23238 bytes, 598 lines)
- class: AutoCartRefillModule extends Module
- super-name: 'Auto Cart Refill' args-tail: , "Restores TNT minecarts to their imported hotbar slots", ModuleCategory.PLAYER
  setting: private final HotbarPatternSetting hotbarPatternSetting = new HotbarPatternSetting("Hotbar Pattern");
  setting: private final DoubleSetting cursorSpeedSetting;
  setting: this.modeSetting = new ChoiceSetting("Mode", "Legit", stringArray);
  setting: this.cursorSpeedSetting = new DoubleSetting("Cursor Speed", (1.0), (100.0), (75.0), (1.0));
- hooks: onDisable, onEnable

## docs/porting/mochi/AutoComboModule.java (13313 bytes, 370 lines)
- class: AutoComboModule extends Module
- super-name: 'Auto Combo' args-tail: , "Automatically resets your sprint by tapping the appropriate key.", ModuleCategory.COMBAT
  setting: private final BooleanSetting onlyOnGroundSetting;
  setting: this.modeSetting = new ChoiceSetting("Mode", "WTap", stringArray);
  setting: this.wTapDurationMsSetting = new DoubleRangeSetting("WTap Duration (ms)", 10.0, 300.0, (40.0), 60.0, (1.0));
  setting: this.sTapDurationMsSetting = new DoubleRangeSetting("STap Duration (ms)", 10.0, (300.0), 40.0, 60.0, (1.0));
  setting: this.smartBandBlocksSetting = new DoubleRangeSetting("Smart Band (Blocks)", 1.0, (5.0), (2.7), (3.0), 0.05);
  setting: this.onlyOnGroundSetting = new BooleanSetting("Only On Ground", false);
  setting: public static BooleanSetting getOnlyOnGroundSetting(AutoComboModule autoComboModule) {
- hooks: onDisable

## docs/porting/mochi/AutoCrystalModule.java (8915 bytes, 280 lines)
- class: AutoCrystalModule extends Module
- super-name: 'Auto Crystal' args-tail: , "Automatically places and detonates crystals", ModuleCategory.COMBAT
  setting: private final DoubleSetting breakDelayTicksSetting;
  setting: private final DoubleSetting placeDelayTicksSetting;
  setting: public static DoubleSetting getBreakDelayTicksSetting(AutoCrystalModule autoCrystalModule) {
  setting: this.placeDelayTicksSetting = new DoubleSetting("Place Delay (Ticks)", 0.0, 20.0, 1.0, (1.0));
  setting: this.breakDelayTicksSetting = new DoubleSetting("Break Delay (Ticks)", (0.0), (20.0), 1.0, (1.0));
- hooks: onEnable

## docs/porting/mochi/AutoDrainModule.java (53542 bytes, 1501 lines)
- class: AutoDrainModule extends Module
- super-name: 'Auto Drain' args-tail: , "Drains enemy-placed water/lava (bucket, or cobweb-replace
  setting: private final BooleanSetting preAimSetting;
  setting: private final DoubleSetting fOVSetting;
  setting: private final BooleanSetting swapBackSetting;
  setting: private final DoubleSetting flickSpeedSetting;
  setting: private final BooleanSetting silentRotationSetting;
  setting: private final BooleanSetting targetWaterSetting;
  setting: private final DoubleSetting radiusSetting;
  setting: private final DoubleSetting restoreDelayMsSetting;
  setting: private final BooleanSetting webLockSetting;
  setting: private final BooleanSetting targetLavaSetting;
  setting: private final BooleanSetting webFallbackSetting;
  setting: public static DoubleSetting getFOVSetting(AutoDrainModule autoDrainModule) {
  setting: public static BooleanSetting getSilentRotationSetting(AutoDrainModule autoDrainModule) {
  setting: this.radiusSetting = new DoubleSetting("Radius", 1.0, 6.0, (4.0), 1.0);
  setting: this.fOVSetting = new DoubleSetting("FOV", 10.0, 180.0, 90.0, 1.0);
  setting: this.targetWaterSetting = new BooleanSetting("Target Water", true);
  setting: this.targetLavaSetting = new BooleanSetting("Target Lava", true);
  setting: this.flickSpeedSetting = new DoubleSetting("Flick Speed", 360.0, 3600.0, 1800.0, (30.0));
  setting: this.silentRotationSetting = new BooleanSetting("Silent Rotation", true);
  setting: this.webLockSetting = new BooleanSetting("Web Lock", true);
  setting: this.preAimSetting = new BooleanSetting("Pre Aim", true);
  setting: this.webFallbackSetting = new BooleanSetting("Web Fallback", true);
  setting: this.swapBackSetting = new BooleanSetting("Swap Back", true);
  setting: this.restoreDelayMsSetting = new DoubleSetting("Restore Delay (ms)", 0.0, (500.0), 100.0, (1.0));
  setting: public static DoubleSetting getRestoreDelayMsSetting(AutoDrainModule autoDrainModule) {
  setting: public static BooleanSetting getWebLockSetting(AutoDrainModule autoDrainModule) {
  setting: public static BooleanSetting getTargetLavaSetting(AutoDrainModule autoDrainModule) {
- hooks: onDisable, onEnable

## docs/porting/mochi/AutoHitCrystalModule.java (43074 bytes, 1214 lines)
- class: AutoHitCrystalModule extends Module
- super-name: 'Auto Hit Crystal' args-tail: , "Places obsidian, then places and breaks crystals on it from your own aim", ModuleCategory.COMBAT
  setting: private final KeybindSetting activationKeySetting = new KeybindSetting("Activation Key", -1, false);
  setting: private final BooleanSetting aimAtCrystalSetting;
  setting: private final BooleanSetting silentSwapSetting;
  setting: private final BooleanSetting fastBreakSetting;
  setting: private final DoubleSetting cyclesSetting;
  setting: private final BooleanSetting switchBackSetting;
  setting: this.modeSetting = new ChoiceSetting("Mode", "Hit Crystal", stringArray);
  setting: this.cyclesSetting = new DoubleSetting("Cycles", 1.0, (10.0), 1.0, (1.0));
  setting: this.obsidianDelayMsSetting = new DoubleRangeSetting("Obsidian Delay (ms)", (0.0), (300.0), (0.0), 0.0, (5.0));
  setting: this.swapDelayMsSetting = new DoubleRangeSetting("Swap Delay (ms)", 0.0, (300.0), 30.0, (50.0), 5.0);
  setting: this.placeDelayMsSetting = new DoubleRangeSetting("Place Delay (ms)", (0.0), (300.0), 0.0, (20.0), 5.0);
  setting: this.breakDelayMsSetting = new DoubleRangeSetting("Break Delay (ms)", 0.0, (300.0), (0.0), (20.0), 5.0);
  setting: this.fastBreakSetting = new BooleanSetting("Fast Break", true);
  setting: this.aimAtCrystalSetting = new BooleanSetting("Aim At Crystal", true);
  setting: this.switchBackSetting = new BooleanSetting("Switch Back", true);
  setting: this.silentSwapSetting = new BooleanSetting("Silent Swap", true);
  setting: this.itemWhitelistSetting = new ItemListSetting("Item Whitelist", predicate, itemArray);
  setting: public static BooleanSetting getSwitchBackSetting(AutoHitCrystalModule autoHitCrystalModule2) {
  setting: public static BooleanSetting getSilentSwapSetting(AutoHitCrystalModule autoHitCrystalModule2) {
  setting: public static BooleanSetting getAimAtCrystalSetting(AutoHitCrystalModule autoHitCrystalModule2) {
  setting: public static DoubleSetting getCyclesSetting(AutoHitCrystalModule autoHitCrystalModule2) {
  setting: public static BooleanSetting getFastBreakSetting(AutoHitCrystalModule autoHitCrystalModule2) {
- hooks: onDisable, onEnable

## docs/porting/mochi/AutoMLGModule.java (8668 bytes, 274 lines)
- class: AutoMLGModule extends Module
- super-name: 'Auto MLG' args-tail: , "Places water before landing", -1, ModuleCategory.MOVEMENT
  setting: private final BooleanSetting pickUpSetting;
  setting: private final DoubleSetting fallDistanceSetting;
  setting: public static BooleanSetting getPickUpSetting(AutoMLGModule autoMLGModule) {
  setting: this.fallDistanceSetting = new DoubleSetting("Fall Distance", (3.0), 40.0, (8.0), (1.0));
  setting: this.pickUpSetting = new BooleanSetting("Pick Up", true);
- hooks: onDisable

## docs/porting/mochi/AutoMaceModule.java (68898 bytes, 1993 lines)
- class: AutoMaceModule extends Module
- super-name: 'Auto Mace' args-tail: , "Automatically swaps maces for attacks.", ModuleCategory.COMBAT
  setting: private final BooleanSetting aimWhileGlidingSetting;
  setting: private final DoubleSetting cooldownMsSetting;
  setting: private final BooleanSetting densityOnlySetting;
  setting: private final BooleanSetting axeOnlySetting;
  setting: private final DoubleSetting shieldDrainMaxCPSSetting;
  setting: private final DoubleSetting aimSpeedSetting;
  setting: private final DoubleSetting aimRangeSetting;
  setting: private final BooleanSetting weaponOnlySetting;
  setting: private final DoubleSetting shieldDrainMinCPSSetting;
  setting: private final DoubleSetting minFallDistSetting;
  setting: private final DoubleSetting densityHeightSetting;
  setting: private final DoubleSetting shieldSlamChanceSetting;
  setting: private final BooleanSetting booleanSetting;
  setting: private final BooleanSetting swapBackSetting;
  setting: private final DoubleSetting initialHitDelaySetting;
  setting: private final DoubleSetting maceFOVSetting;
  setting: private final BooleanSetting triggerWhileGlidingSetting;
  setting: public static DoubleSetting getCooldownMsSetting(AutoMaceModule autoMaceModule) {
  setting: public static DoubleSetting getAimSpeedSetting(AutoMaceModule autoMaceModule) {
  setting: public static DoubleSetting getShieldDrainMaxCPSSetting(AutoMaceModule autoMaceModule) {
  setting: public static BooleanSetting getBooleanSetting(AutoMaceModule autoMaceModule) {
  setting: public static DoubleSetting getMinFallDistSetting(AutoMaceModule autoMaceModule) {
  setting: public static DoubleSetting getShieldDrainMinCPSSetting(AutoMaceModule autoMaceModule) {
  setting: this.aimRangeSetting = new DoubleSetting("Aim Range", (1.0), (10.0), (5.0), 0.1);
  setting: this.densityOnlySetting = new BooleanSetting("Density Only", false);
  setting: this.aimModeSetting = new ChoiceSetting("Aim Mode", "Horizontal + Vertical", stringArray);
  setting: this.aimWhileGlidingSetting = new BooleanSetting("Aim while gliding", false);
  setting: this.triggerWhileGlidingSetting = new BooleanSetting("Trigger while gliding", false);
  setting: this.swapBackSetting = new BooleanSetting("Swap Back", true);
  setting: this.aimSpeedSetting = new DoubleSetting("Aim Speed", (0.0), (50.0), (10.0), 0.1);
  setting: this.minFallDistSetting = new DoubleSetting("Min Fall Dist", 0.0, (5.0), (3.0), 0.1);
  setting: this.cooldownMsSetting = new DoubleSetting("Cooldown (ms)", 100.0, 2000.0, (505.0), 1.0);
  setting: this.shieldBreakSetting = new ChoiceSetting("Shield Break", "Shield Slam", stringArray2);
  setting: this.weaponOnlySetting = new BooleanSetting("Weapon Only", true);
  setting: this.stopAimSetting = new ChoiceSetting("Stop Aim", "Hitbox Edge", stringArray3);
  setting: this.shieldSlamTicksSetting = new DoubleRangeSetting("Shield Slam Ticks", 0.0, 20.0, 2.0, (4.0), 1.0);
  setting: this.shieldSlamChanceSetting = new DoubleSetting("Shield Slam Chance", 0.0, 100.0, (100.0), 1.0);
  setting: this.axeOnlySetting = new BooleanSetting("Axe Only", false);
  setting: this.shieldDrainMinCPSSetting = new DoubleSetting("Shield Drain Min CPS", 1.0, (50.0), (45.0), 1.0);
  setting: this.shieldDrainMaxCPSSetting = new DoubleSetting("Shield Drain Max CPS", 1.0, 50.0, (50.0), (1.0));
  setting: this.initialHitDelaySetting = new DoubleSetting("Initial Hit Delay", 0.0, 5.0, (0.0), 1.0);
  setting: this.maceFOVSetting = new DoubleSetting("Mace FOV", (10.0), 360.0, (360.0), (1.0));
  setting: this.densityHeightSetting = new DoubleSetting("Density Height", 1.0, 15.0, 6.0, (0.1));
  setting: public static DoubleSetting getShieldSlamChanceSetting(AutoMaceModule autoMaceModule) {
  setting: public static BooleanSetting getAxeOnlySetting(AutoMaceModule autoMaceModule) {
  setting: public static DoubleSetting getMaceFOVSetting(AutoMaceModule autoMaceModule) {
- hooks: onDisable

## docs/porting/mochi/AutoPotModule.java (12527 bytes, 399 lines)
- class: AutoPotModule extends Module
- super-name: 'Auto Pot' args-tail: , "Automatically throws health potions.", ModuleCategory.COMBAT
  setting: private final BooleanSetting randomizationSetting;
  setting: private final DoubleSetting strengthSetting;
  setting: private final DoubleSetting healthSetting;
  setting: private final BooleanSetting silentSetting;
  setting: private final DoubleSetting responseSetting;
  setting: private final DoubleSetting randomnessSetting;
  setting: private final DoubleSetting potToHealthSetting;
  setting: public static BooleanSetting getSilentSetting(AutoPotModule autoPotModule) {
  setting: public static DoubleSetting getRandomnessSetting(AutoPotModule autoPotModule) {
  setting: public static BooleanSetting getRandomizationSetting(AutoPotModule autoPotModule) {
  setting: public static DoubleSetting getPotToHealthSetting(AutoPotModule autoPotModule) {
  setting: this.healthSetting = new DoubleSetting("Health", (1.0), (20.0), (10.0), (1.0));
  setting: this.potToHealthSetting = new DoubleSetting("Pot To Health", (1.0), (20.0), 18.0, (1.0));
  setting: this.strengthSetting = new DoubleSetting("Strength", (1.0), (20.0), (10.0), 1.0);
  setting: this.responseSetting = new DoubleSetting("Response", (0.0), (100.0), (60.0), 1.0);
  setting: this.randomnessSetting = new DoubleSetting("Randomness", 1.0, 100.0, (10.0), (1.0));
  setting: this.silentSetting = new BooleanSetting("Silent", true);
  setting: this.randomizationSetting = new BooleanSetting("Randomization", false);
  setting: this.randomDelayMsSetting = new DoubleRangeSetting("Random Delay (ms)", 0.0, 500.0, (0.0), 25.0, 1.0);
- hooks: onDisable, onEnable

## docs/porting/mochi/AutoReconnectModule.java (3365 bytes, 97 lines)
- class: AutoReconnectModule extends Module
- super-name: 'Auto Reconnect' args-tail: , "Reconnects to the last server after being disconnected.", ModuleCategory.PLAYER
  setting: private final BooleanSetting notifySetting;
  setting: private final DoubleSetting delaySSetting;
  setting: public static BooleanSetting getNotifySetting(AutoReconnectModule autoReconnectModule) {
  setting: this.delaySSetting = new DoubleSetting("Delay (s)", 1.0, (60.0), (5.0), (1.0));
  setting: this.notifySetting = new BooleanSetting("Notify", true);
- hooks: onDisable

## docs/porting/mochi/AutoRespawnModule.java (1450 bytes, 48 lines)
- class: AutoRespawnModule extends Module
- super-name: 'Auto Respawn' args-tail: , "Respawns you automatically after death.", ModuleCategory.PLAYER
  setting: private final DoubleSetting delayTicksSetting = new DoubleSetting("Delay (ticks)", 0.0, 40.0, 0.0, 1.0);
  setting: public static DoubleSetting getDelayTicksSetting(AutoRespawnModule autoRespawnModule) {
- hooks: onDisable

## docs/porting/mochi/AutoStunModule.java (32071 bytes, 1011 lines)
- class: AutoStunModule extends Module
- super-name: 'Auto Stun' args-tail: , "Sword-to-axe shield stunner", ModuleCategory.COMBAT
  setting: private final DoubleSetting breakChanceSetting;
  setting: private final BooleanSetting autoStunSetting;
  setting: private final BooleanSetting onlyWeaponSetting;
  setting: private final DoubleSetting stunChanceSetting;
  setting: private final BooleanSetting swapBackSetting;
  setting: public static DoubleSetting getStunChanceSetting(AutoStunModule autoStunModule) {
  setting: public static BooleanSetting getOnlyWeaponSetting(AutoStunModule autoStunModule) {
  setting: this.reactionTimeTicksSetting = new DoubleRangeSetting("Reaction Time (Ticks)", (0.0), (20.0), 1.0, 2.0, 1.0);
  setting: this.breakChanceSetting = new DoubleSetting("Break Chance (%)", (0.0), 100.0, (100.0), (1.0));
  setting: this.stunChanceSetting = new DoubleSetting("Stun Chance (%)", 0.0, 100.0, (100.0), 1.0);
  setting: this.modeSetting = new ChoiceSetting("Mode", "On Hit", stringArray);
  setting: this.onlyWeaponSetting = new BooleanSetting("Only Weapon", true);
  setting: this.swapBackSetting = new BooleanSetting("Swap Back", true);
  setting: this.autoStunSetting = new BooleanSetting("Auto Stun", true);
  setting: public static BooleanSetting getSwapBackSetting(AutoStunModule autoStunModule) {
- hooks: onDisable, onEnable, onPlayerStatus

## docs/porting/mochi/AutoToolModule.java (7808 bytes, 224 lines)
- class: AutoToolModule extends Module
- super-name: 'AutoTool' args-tail: , "Snaps to the fastest tool while breaking blocks", ModuleCategory.PLAYER
  setting: private final BooleanSetting swapBackSetting;
  setting: private final DoubleSetting durabilityFloorSetting;
  setting: private final BooleanSetting onlyEffectiveToolsSetting;
  setting: this.onlyEffectiveToolsSetting = new BooleanSetting("Only Effective Tools", false);
  setting: this.durabilityFloorSetting = new DoubleSetting("Durability Floor", 0.0, (200.0), 0.0, (1.0));
  setting: this.swapBackSetting = new BooleanSetting("Swap Back", true);
- hooks: onDisable, onDisconnect, onEnable, onTick, onWorldChange

## docs/porting/mochi/AutoTotemModule.java (31312 bytes, 979 lines)
- class: AutoTotemModule extends Module
- super-name: 'Auto Totem' args-tail: , "Keeps a totem in your offhand or a chosen hotbar slot", ModuleCategory.PLAYER
  setting: private final BooleanSetting strictTickPacingSetting;
  setting: private final DoubleSetting silentRetriesSetting;
  setting: private final DoubleSetting fumbleDelayMsSetting;
  setting: private final BooleanSetting legitFallbackSetting;
  setting: private final BooleanSetting autoCloseSetting;
  setting: private final BooleanSetting autoOpenInvSetting;
  setting: private final BooleanSetting clickSimSetting;
  setting: private final BooleanSetting hotbarSetting;
  setting: private final DoubleSetting cursorSpeedSetting;
  setting: private final DoubleSetting retryDelayMsSetting;
  setting: private final BooleanSetting debugMessagesSetting;
  setting: private final DoubleSetting fastDelayMsSetting;
  setting: private final BooleanSetting simCursorSetting;
  setting: private final DoubleSetting fumbleChanceSetting;
  setting: public static BooleanSetting getClickSimSetting(AutoTotemModule autoTotemModule) {
  setting: public static DoubleSetting getSilentRetriesSetting(AutoTotemModule autoTotemModule) {
  setting: public static BooleanSetting getSimCursorSetting(AutoTotemModule autoTotemModule) {
  setting: public static BooleanSetting getDebugMessagesSetting(AutoTotemModule autoTotemModule) {
  setting: public static BooleanSetting getHotbarSetting(AutoTotemModule autoTotemModule) {
  setting: this.openModeSetting = new ChoiceSetting("Open Mode", "Silent", stringArray);
  setting: this.hotbarSetting = new BooleanSetting("Hotbar", false);
  setting: this.hotbarSlotSetting = new HotbarSlotSetting("Hotbar Slot", 1);
  setting: this.silentRetriesSetting = new DoubleSetting("Silent Retries", 0.0, 5.0, (2.0), (1.0));
  setting: this.retryDelayMsSetting = new DoubleSetting("Retry Delay (ms)", 0.0, (500.0), 120.0, 5.0);
  setting: this.legitFallbackSetting = new BooleanSetting("Legit Fallback", true);
  setting: this.strictTickPacingSetting = new BooleanSetting("Strict Tick Pacing", true);
  setting: this.autoOpenInvSetting = new BooleanSetting("Auto Open Inv", true);
  setting: this.autoCloseSetting = new BooleanSetting("Auto Close", true);
  setting: this.clickSimSetting = new BooleanSetting("ClickSim", false);
  setting: this.simCursorSetting = new BooleanSetting("SimCursor", false);
  setting: this.cursorSpeedSetting = new DoubleSetting("Cursor Speed", (1.0), (100.0), (18.0), 1.0);
  setting: this.cursorModeSetting = new ChoiceSetting("Cursor Mode", "Smooth", stringArray);
  setting: this.fastDelayMsSetting = new DoubleSetting("Fast Delay (ms)", 0.0, (300.0), (67.0), 1.0);
  setting: this.fumbleDelayMsSetting = new DoubleSetting("Fumble Delay (ms)", 0.0, 800.0, 325.0, (1.0));
  setting: this.fumbleChanceSetting = new DoubleSetting("Fumble Chance %", 0.0, (100.0), 55.0, 1.0);
  setting: this.debugMessagesSetting = new BooleanSetting("Debug Messages", false);
  setting: public static DoubleSetting getFumbleChanceSetting(AutoTotemModule autoTotemModule) {
  setting: public static BooleanSetting getAutoOpenInvSetting(AutoTotemModule autoTotemModule) {
  setting: public static DoubleSetting getFumbleDelayMsSetting(AutoTotemModule autoTotemModule) {
- hooks: onDisable, onEnable

## docs/porting/mochi/AutoWebModule.java (35282 bytes, 1131 lines)
- class: AutoWebModule extends Module
- super-name: 'Auto Web' args-tail: , "Web macro (On Key
  setting: private final DoubleSetting swapBackDelaySetting;
  setting: private final DoubleSetting aimSpeedSetting;
  setting: private final BooleanSetting stunWebSetting;
  setting: private final DoubleSetting autoPlaceDelaySetting;
  setting: private final BooleanSetting swapBackSetting;
  setting: private final DoubleSetting placeDelaySetting;
  setting: private final DoubleSetting predictionTimeSetting;
  setting: private final DoubleSetting restoreDelayMsSetting;
  setting: private final BooleanSetting silentRotationSetting;
  setting: public static DoubleSetting getAimSpeedSetting(AutoWebModule autoWebModule) {
  setting: public static BooleanSetting getSwapBackSetting(AutoWebModule autoWebModule) {
  setting: public static BooleanSetting getSilentRotationSetting(AutoWebModule autoWebModule) {
  setting: this.modeSetting = new ChoiceSetting("Mode", "On Key", stringArray);
  setting: this.activationKeySetting = new KeybindSetting("Activation Key", 71, false);
  setting: this.placeDelaySetting = new DoubleSetting("Place Delay", 0.0, 100.0, 0.0, (1.0));
  setting: this.swapBackDelaySetting = new DoubleSetting("SwapBack Delay", 0.0, (100.0), (0.0), 1.0);
  setting: this.swapBackSetting = new BooleanSetting("SwapBack", true);
  setting: this.stunWebSetting = new BooleanSetting("Stun Web", true);
  setting: this.targetsSetting = new ChoiceSetting("Targets", "Players", stringArray);
  setting: this.autoPlaceDelaySetting = new DoubleSetting("Auto Place Delay", (0.0), 100.0, (50.0), (1.0));
  setting: this.restoreDelayMsSetting = new DoubleSetting("Restore Delay (ms)", 0.0, (100.0), 100.0, (1.0));
  setting: this.predictionTimeSetting = new DoubleSetting("Prediction Time", (0.1), 2.0, 0.5, 0.1);
  setting: this.aimSpeedSetting = new DoubleSetting("Aim Speed", 1.0, 50.0, 30.0, 1.0);
  setting: this.silentRotationSetting = new BooleanSetting("Silent Rotation", true);
  setting: public static DoubleSetting getPredictionTimeSetting(AutoWebModule autoWebModule) {
- hooks: onDisable, onEnable, onPlayerStatus

## docs/porting/mochi/AutoWindChargeModule.java (17704 bytes, 555 lines)
- class: AutoWindChargeModule extends Module
- super-name: 'Auto Wind Charge' args-tail: , "Flicks down, throws a wind charge and jumps with it", -1, ModuleCategory.MOVEMENT
  setting: private final BooleanSetting swapBackSetting;
  setting: private final DoubleSetting speedSetting;
  setting: this.aimSetting = new ChoiceSetting("Aim", "Legit", stringArray);
  setting: this.modeSetting = new ChoiceSetting("Mode", "On Key", "On Key", "On Throw");
  setting: this.activationKeySetting = new KeybindSetting("Activation Key", 71, false);
  setting: this.speedSetting = new DoubleSetting("Speed", (1.0), (10.0), 5.0, 0.5);
  setting: this.swapBackSetting = new BooleanSetting("Swap Back", true);
- hooks: onDisable, onEnable

## docs/porting/mochi/BreachSwapModule.java (12546 bytes, 387 lines)
- class: BreachSwapModule extends Module
- super-name: 'Breach Swap' args-tail: , "Switches to a Breach enchanted mace when attacking", ModuleCategory.COMBAT
  setting: private final BooleanSetting swordOnlySetting;
  setting: private final DoubleSetting maxFallHeightSetting;
  setting: private final BooleanSetting ignoreShieldsSetting;
  setting: private final BooleanSetting onlyCritsSetting = new BooleanSetting("Only Crits", true);
  setting: this.ignoreShieldsSetting = new BooleanSetting("Ignore Shields", true);
  setting: this.swordOnlySetting = new BooleanSetting("Sword Only", true);
  setting: this.switchDelayTicksSetting = new DoubleRangeSetting("Switch Delay (Ticks)", 0.0, 10.0, 1.0, (5.0), 1.0);
  setting: this.maxFallHeightSetting = new DoubleSetting("Max Fall Height", (0.0), (5.0), 1.5, (0.1));
- hooks: onDisable, onEnable

## docs/porting/mochi/ClickGuiLauncherModule.java (388 bytes, 16 lines)
- class: ClickGuiLauncherModule extends ClickGuiModule
- hooks: onEnable

## docs/porting/mochi/ClickGuiModule.java (14943 bytes, 465 lines)
- class: ClickGuiModule extends Module
- super-name: 'Click Gui' args-tail: , "Opens the Mochi ClickGUI", 344, ModuleCategory.CLIENT
  setting: public static final BooleanSetting uISoundsSetting;
  setting: public static final ColorSetting accentColorSetting;
  setting: public static final DoubleSetting legacyOpacitySetting;
  setting: public static final BooleanSetting showSearchSetting;
  setting: public static final BooleanSetting autoFocusSearchSetting;
  setting: public static final BooleanSetting searchSettingNamesSetting;
  setting: public static final BooleanSetting showModuleDescriptionsSetting;
  setting: public static final DoubleSetting openingDurationSetting;
  setting: public static final DoubleSetting uIScaleSetting;
  setting: public static final DoubleSetting camoSpeedSetting;
  setting: public static final BooleanSetting gradientSetting;
  setting: public static final DoubleSetting blurStrengthSetting;
  setting: public static final BooleanSetting onlyOnModuleSetting;
  setting: public static final DoubleSetting legacyBlurStrengthSetting;
  setting: public static final BooleanSetting glassPanelsSetting;
  setting: public static final BooleanSetting cursorHighlightSetting;
  setting: public static final BooleanSetting backgroundBlurSetting;
  setting: public static final BooleanSetting bloomSetting;
  setting: public static final BooleanSetting reducedMotionSetting;
  setting: public static final DoubleSetting opacitySetting;
  setting: public static final BooleanSetting legacyUiSoundsSetting;
  setting: public static final DoubleSetting glassRefractionSetting;
  setting: public static final DoubleSetting closingDurationSetting;
  setting: public static final DoubleSetting glassBlurSetting;
  setting: public static final DoubleSetting bloomIntensitySetting;
  setting: public static final BooleanSetting legacyBackgroundBlurSetting;
  setting: themeSetting = new ThemeChoiceSetting("Theme", ThemeManager.getString2(), ThemeManager.computeStringArray());
  setting: uISoundsSetting = new BooleanSetting("UI Sounds", true);
  setting: accentSourceSetting = new ChoiceSetting("Accent Source", "Theme", "Theme", "Custom");
  setting: accentColorSetting = new ColorSetting("Accent Color", new Color(255, 167, 199));
  setting: showSearchSetting = new BooleanSetting("Show Search", true);
  setting: autoFocusSearchSetting = new BooleanSetting("Auto-focus Search", true);
  setting: searchSettingNamesSetting = new BooleanSetting("Search Setting Names", true);
  setting: showModuleDescriptionsSetting = new BooleanSetting("Show Module Descriptions", true);
  setting: uIScaleSetting = new DoubleSetting("UI Scale", 0.75, 1.25, 1.0, 0.05);
  setting: backdropModeSetting = new ChoiceSetting("Backdrop Mode", "Aurora", stringArray);
  setting: gradientSetting = new BooleanSetting("Gradient", false);
  setting: onlyOnModuleSetting = new BooleanSetting("Only On Module", false);
  setting: camoSpeedSetting = new DoubleSetting("Camo Speed", 0.1, (2.5), (0.8), 0.05);
  setting: opacitySetting = new DoubleSetting("Opacity", (1.0), 100.0, (72.0), (1.0));
  setting: glassPanelsSetting = new BooleanSetting("Glass Panels", true);
  setting: glassBlurSetting = new DoubleSetting("Glass Blur", (4.0), 40.0, 18.0, 1.0);
  setting: glassRefractionSetting = new DoubleSetting("Glass Refraction", 0.0, 20.0, (10.0), 1.0);
  setting: cursorHighlightSetting = new BooleanSetting("Cursor Highlight", true);
  setting: backgroundBlurSetting = new BooleanSetting("Background Blur", false);
  setting: blurStrengthSetting = new DoubleSetting("Blur Strength", (1.0), 30.0, 14.0, 1.0);
  setting: blurQualitySetting = new ChoiceSetting("Blur Quality", "Balanced", stringArray2);
  setting: bloomSetting = new BooleanSetting("Bloom", true);
  setting: bloomIntensitySetting = new DoubleSetting("Bloom Intensity", (0.0), (200.0), 100.0, 5.0);
  setting: openingDurationSetting = new DoubleSetting("Opening Duration", (0.0), (1000.0), 320.0, (10.0));
  setting: closingDurationSetting = new DoubleSetting("Closing Duration", 0.0, 1000.0, (220.0), (10.0));
  setting: easingSetting = new ChoiceSetting("Easing", "Ease Out Cubic", stringArray3);
  setting: reducedMotionSetting = new BooleanSetting("Reduced Motion", false);
  setting: gUIFontSetting = new ChoiceSetting("GUI Font", "Quicksand", "Quicksand");
- hooks: onEnable

## docs/porting/mochi/ClickSimulationModule.java (1226 bytes, 36 lines)
- class: ClickSimulationModule extends Module
- super-name: 'Click Simulation' args-tail: , "Dispatches module input as verified, self-releasing simulated clicks", -1, ModuleCategory.CLIENT
  setting: private final BooleanSetting simulateAttacksSetting;
  setting: private final BooleanSetting simulateBlockUseSetting = new BooleanSetting("Simulate Block Use", true);
  setting: public static BooleanSetting getSimulateAttacksSetting(ClickSimulationModule clickSimulationModule) {
  setting: public static BooleanSetting getSimulateBlockUseSetting(ClickSimulationModule clickSimulationModule) {
  setting: this.simulateAttacksSetting = new BooleanSetting("Simulate Attacks", false);

## docs/porting/mochi/ConfigManagerModule.java (348 bytes, 14 lines)
- class: ConfigManagerModule extends Module
- super-name: 'Config Manager' args-tail: , "Opens the config manager", -1, ModuleCategory.CLIENT
- hooks: onEnable

## docs/porting/mochi/CoordinatesModule.java (11055 bytes, 270 lines)
- class: CoordinatesModule extends Module
- super-name: 'Coordinates' args-tail: , "Your position, facing, dimension and biome", -1, ModuleCategory.RENDER
  setting: private final BooleanSetting shadowSetting;
  setting: private final DoubleSetting sizeSetting;
  setting: private final DoubleSetting decimalsSetting;
  setting: private final BooleanSetting facingSetting;
  setting: private final DoubleSetting bGAlphaSetting;
  setting: private final BooleanSetting uppercaseSetting;
  setting: private final DoubleSetting paddingSetting;
  setting: private final ChoiceSetting modeSetting = new ChoiceSetting("Mode", "Full", "Full", "Compact");
  setting: private final BooleanSetting camoSetting;
  setting: private final BooleanSetting colouredAxesSetting;
  setting: private final BooleanSetting biomeSetting;
  setting: private final BooleanSetting dimensionSetting = new BooleanSetting("Dimension", false);
  setting: this.biomeSetting = new BooleanSetting("Biome", false);
  setting: this.facingSetting = new BooleanSetting("Facing", true);
  setting: this.colouredAxesSetting = new BooleanSetting("Coloured Axes", true);
  setting: this.uppercaseSetting = new BooleanSetting("Uppercase", true);
  setting: this.decimalsSetting = new DoubleSetting("Decimals", 0.0, 2.0, 1.0, 1.0);
  setting: this.sizeSetting = new DoubleSetting("Size", 7.0, 24.0, 11.5, 0.5);
  setting: this.paddingSetting = new DoubleSetting("Padding", 2.0, 14.0, 8.0, 1.0);
  setting: this.bGAlphaSetting = new DoubleSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);
  setting: this.shadowSetting = new BooleanSetting("Shadow", true);
  setting: this.camoSetting = new BooleanSetting("Camo", false);

## docs/porting/mochi/CrystalOptimizerModule.java (3105 bytes, 70 lines)
- class: CrystalOptimizerModule extends Module
- super-name: 'Crystal Optimizer' args-tail: , "Makes crystals disappear faster client-side for quicker placement.", -1, ModuleCategory.COMBAT

## docs/porting/mochi/DynamicIslandModule.java (29423 bytes, 679 lines)
- class: DynamicIslandModule extends Module
- super-name: 'Dynamic Island' args-tail: , "Displays an animated media and game HUD", -1, ModuleCategory.RENDER
  setting: private final BooleanSetting animationsSetting;
  setting: private final DoubleSetting opacitySetting;
  setting: private final BooleanSetting ySetting;
  setting: private final BooleanSetting pingSetting;
  setting: private final BooleanSetting blurSetting;
  setting: private final BooleanSetting xSetting;
  setting: private final BooleanSetting tPSSetting;
  setting: private final DoubleSetting animationSpeedSetting;
  setting: private final DoubleSetting sizeSetting = new DoubleSetting("Size", 8.0, 32.0, 23.0, 1.0);
  setting: private final BooleanSetting spotifySetting;
  setting: private final BooleanSetting camoSetting;
  setting: private final BooleanSetting fPSSetting;
  setting: private final BooleanSetting zSetting;
  setting: private final BooleanSetting adaptiveSpotifyColorsSetting;
  setting: private final DoubleSetting blurRadiusSetting;
  setting: private final BooleanSetting coordinatesSetting;
  setting: private final DoubleSetting themeTintSetting;
  setting: this.opacitySetting = new DoubleSetting("Opacity", 0.0, 100.0, 86.0, 1.0);
  setting: this.themeTintSetting = new DoubleSetting("Theme Tint", 0.0, 100.0, 35.0, 1.0);
  setting: this.spotifySetting = new BooleanSetting("Spotify", true);
  setting: this.adaptiveSpotifyColorsSetting = new BooleanSetting("Adaptive Spotify Colors", true);
  setting: this.fPSSetting = new BooleanSetting("FPS", true);
  setting: this.pingSetting = new BooleanSetting("Ping", true);
  setting: this.tPSSetting = new BooleanSetting("TPS", true);
  setting: this.coordinatesSetting = new BooleanSetting("Coordinates", false);
  setting: this.xSetting = new BooleanSetting("X", true);
  setting: this.ySetting = new BooleanSetting("Y", true);
  setting: this.zSetting = new BooleanSetting("Z", true);
  setting: this.blurSetting = new BooleanSetting("Blur", true);
  setting: this.camoSetting = new BooleanSetting("Camo", false);
  setting: this.blurRadiusSetting = new DoubleSetting("Blur Radius", 4.0, 48.0, 26.0, 1.0);
  setting: this.blurQualitySetting = new ChoiceSetting("Blur Quality", "Balanced", "Performance", "Balanced", "Quality");
  setting: this.animationsSetting = new BooleanSetting("Animations", true);
  setting: this.animationStyleSetting = new ChoiceSetting("Animation Style", "Spring", "Spring", "Smooth", "Linear");
  setting: this.animationSpeedSetting = new DoubleSetting("Animation Speed", 0.25, 3.0, 1.0, 0.05);
- hooks: onDisable, onEnable

## docs/porting/mochi/ESPModule.java (18153 bytes, 373 lines)
- class: ESPModule extends Module
- super-name: 'ESP' args-tail: , "Draws entities through walls with labels", -1, ModuleCategory.RENDER
  setting: private final BooleanSetting outlineSetting;
  setting: private final BooleanSetting fillSetting;
  setting: private final BooleanSetting healthSetting;
  setting: private final BooleanSetting distanceSetting;
  setting: private final ChoiceSetting modeSetting = new ChoiceSetting("Mode", "Box", "Box", "Corners", "Filled", "3D Box");
  setting: private final BooleanSetting showSelfSetting;
  setting: private final BooleanSetting labelBackgroundSetting;
  setting: private final ColorSetting hostileColorSetting;
  setting: private final DoubleSetting labelSizeSetting;
  setting: private final ColorSetting playerColorSetting;
  setting: private final BooleanSetting nameSetting;
  setting: private final BooleanSetting playersSetting;
  setting: private final BooleanSetting passivesSetting;
  setting: private final DoubleSetting rangeSetting;
  setting: private final ColorSetting passiveColorSetting;
  setting: private final BooleanSetting hostilesSetting;
  setting: private final DoubleSetting fillAlphaSetting;
  setting: private final BooleanSetting teamCheckSetting;
  setting: private final BooleanSetting healthBarSetting;
  setting: private final ColorSetting friendColorSetting;
  setting: private final BooleanSetting fadeInSetting;
  setting: this.outlineSetting = new BooleanSetting("Outline", true);
  setting: this.fillSetting = new BooleanSetting("Fill", false);
  setting: this.fillAlphaSetting = new DoubleSetting("Fill Alpha", 0.0, 120.0, 38.0, 2.0);
  setting: this.healthBarSetting = new BooleanSetting("Health Bar", true);
  setting: this.nameSetting = new BooleanSetting("Name", true);
  setting: this.healthSetting = new BooleanSetting("Health", true);
  setting: this.distanceSetting = new BooleanSetting("Distance", true);
  setting: this.labelSizeSetting = new DoubleSetting("Label Size", 7.0, 16.0, 9.0, 1.0);
  setting: this.labelBackgroundSetting = new BooleanSetting("Label Background", true);
  setting: this.rangeSetting = new DoubleSetting("Range", 10.0, 256.0, 96.0, 4.0);
  setting: this.showSelfSetting = new BooleanSetting("Show Self", false);
  setting: this.playersSetting = new BooleanSetting("Players", true);
  setting: this.passivesSetting = new BooleanSetting("Passives", false);
  setting: this.hostilesSetting = new BooleanSetting("Hostiles", true);
  setting: this.teamCheckSetting = new BooleanSetting("Team Check", true);
  setting: this.colorModeSetting = new ChoiceSetting("Color Mode", "Theme", "Theme", "Per Type");
  setting: this.playerColorSetting = new ColorSetting("Player Color", new Color(255, 255, 255));
  setting: this.passiveColorSetting = new ColorSetting("Passive Color", new Color(120, 235, 120));
  setting: this.hostileColorSetting = new ColorSetting("Hostile Color", new Color(255, 85, 85));
  setting: this.friendColorSetting = new ColorSetting("Friend Color", new Color(176, 96, 232));
  setting: this.fadeInSetting = new BooleanSetting("Fade In", true);
- hooks: onDisable

## docs/porting/mochi/FastXPModule.java (7694 bytes, 207 lines)
- class: FastXPModule extends Module
- super-name: 'Fast XP' args-tail: , "Throws XP bottles at randomized CPS while holding use", ModuleCategory.PLAYER
  setting: private final DoubleSetting skipChanceSetting;
  setting: private final DoubleSetting varianceSetting;
  setting: private final BooleanSetting clickSimSetting;
  setting: private final BooleanSetting offHandSetting;
  setting: public static BooleanSetting getClickSimSetting(FastXPModule fastXPModule) {
  setting: this.cPSSetting = new DoubleRangeSetting("CPS", (0.0), (20.0), (10.0), (15.0), 1.0);
  setting: this.varianceSetting = new DoubleSetting("Variance", 0.0, 80.0, (15.0), (1.0));
  setting: this.skipChanceSetting = new DoubleSetting("Skip Chance", 0.0, 30.0, 3.0, 1.0);
  setting: this.clickSimSetting = new BooleanSetting("Click Sim", false);
  setting: this.offHandSetting = new BooleanSetting("Off Hand", true);
- hooks: onDisable, onEnable

## docs/porting/mochi/FreeCamModule.java (10393 bytes, 334 lines)
- class: FreeCamModule extends Module
- super-name: 'Free Cam' args-tail: , "Spectate freely while your body stays in place.", ModuleCategory.PLAYER
  setting: private final DoubleSetting speedSetting;
  setting: private final BooleanSetting holdModeSetting;
  setting: this.speedSetting = new DoubleSetting("Speed", 0.1, 10.0, 2.0, (0.1));
  setting: this.holdModeSetting = new BooleanSetting("Hold Mode", false);
- hooks: onDisable, onEnable

## docs/porting/mochi/FriendsModule.java (2348 bytes, 75 lines)
- class: FriendsModule extends Module
- super-name: 'Friends' args-tail: , "Manage players that combat modules should ignore", -1, ModuleCategory.CLIENT
  setting: private final KeybindSetting friendKeySetting = new KeybindSetting("Friend Key", -1, false);
- hooks: onEnable

## docs/porting/mochi/FullBrightModule.java (3394 bytes, 87 lines)
- class: FullBrightModule extends Module
- super-name: 'Full Bright' args-tail: , "Removes darkness with a smooth light ramp", ModuleCategory.RENDER
  setting: private final ChoiceSetting modeSetting = new ChoiceSetting("Mode", "Both", "Both", "Gamma", "Night Vision");
  setting: private final DoubleSetting fadeDurationMsSetting;
  setting: private final DoubleSetting gammaLevelSetting = new DoubleSetting("Gamma Level", 0.1, 1.0, 1.0, 0.05);
  setting: private final BooleanSetting smoothFadeSetting = new BooleanSetting("Smooth Fade", true);
  setting: this.fadeDurationMsSetting = new DoubleSetting("Fade Duration (ms)", 100.0, 2000.0, 450.0, 50.0);
- hooks: onDisable, onEnable

## docs/porting/mochi/GroupedModule.java (423 bytes, 20 lines)

## docs/porting/mochi/HitCobModule.java (6378 bytes, 142 lines)
- class: HitCobModule extends Module
- super-name: 'Hit Cob' args-tail: , "Places cobweb at player feet when you hit them (DO NOT USE ITS BEING TESTED

## docs/porting/mochi/HitFXModule.java (13545 bytes, 247 lines)
- class: HitFXModule extends Module
- super-name: 'Hit FX' args-tail: , "3D particles that burst off targets when hit", -1, ModuleCategory.RENDER
  setting: private final DoubleSetting particleCountSetting;
  setting: private final DoubleSetting particleSizeSetting;
  setting: private final ChoiceSetting colorModeSetting = new ChoiceSetting("Color Mode", "Mochi Theme", "Mochi Theme", "Custom", "Rainbow");
  setting: private final BooleanSetting impactRingSetting;
  setting: private final DoubleSetting gravitySetting;
  setting: private final DoubleSetting hueJitterSetting;
  setting: private final BooleanSetting glowSetting;
  setting: private final DoubleSetting ringSizeSetting;
  setting: private final DoubleSetting upwardBiasSetting;
  setting: private final DoubleSetting speedSetting;
  setting: private final ColorSetting customColorSetting = new ColorSetting("Custom Color", new Color(255, 105, 151));
  setting: private final DoubleSetting spreadSetting;
  setting: private final BooleanSetting streaksSetting;
  setting: private final DoubleSetting lifetimeSSetting;
  setting: this.particleCountSetting = new DoubleSetting("Particle Count", 6.0, 48.0, 22.0, 1.0);
  setting: this.particleSizeSetting = new DoubleSetting("Particle Size", 1.0, 8.0, 4.0, 0.5);
  setting: this.speedSetting = new DoubleSetting("Speed", 0.5, 3.0, 1.4, 0.1);
  setting: this.spreadSetting = new DoubleSetting("Spread", 0.2, 3.0, 1.0, 0.1);
  setting: this.upwardBiasSetting = new DoubleSetting("Upward Bias", 0.0, 2.0, 0.6, 0.1);
  setting: this.gravitySetting = new DoubleSetting("Gravity", 0.0, 2.5, 0.4, 0.05);
  setting: this.lifetimeSSetting = new DoubleSetting("Lifetime (s)", 0.2, 2.0, 0.75, 0.05);
  setting: this.hueJitterSetting = new DoubleSetting("Hue Jitter", 0.0, 1.0, 0.0, 0.05);
  setting: this.glowSetting = new BooleanSetting("Glow", true);
  setting: this.streaksSetting = new BooleanSetting("Streaks", true);
  setting: this.impactRingSetting = new BooleanSetting("Impact Ring", true);
  setting: this.ringSizeSetting = new DoubleSetting("Ring Size", 0.2, 1.5, 0.6, 0.05);
- hooks: onDisable

## docs/porting/mochi/HitSelectModule.java (10265 bytes, 337 lines)
- class: HitSelectModule extends Module
- super-name: 'HitSelect' args-tail: , "Holds the click back until the hit counts, and the right-click with it", ModuleCategory.COMBAT
  setting: private final DoubleSetting chanceSetting;
  setting: this.modeSetting = new ChoiceSetting("Mode", "Right-click use cancel", stringArray);
  setting: this.chanceSetting = new DoubleSetting("Chance %", 0.0, (100.0), 90.0, 1.0);
  setting: this.preferenceSetting = new ChoiceSetting("Preference", "KB reduction", "KB reduction", "Critical hits");
- hooks: onDisable

## docs/porting/mochi/HoverTotemModule.java (14296 bytes, 407 lines)
- class: HoverTotemModule extends Module
- super-name: 'Hover Totem' args-tail: , "Puts a totem in your offhand and hotbar once hovered", -1, ModuleCategory.PLAYER
  setting: private final DoubleSetting sDThresholdSetting;
  setting: private final DoubleSetting baseDelaySetting;
  setting: public static final BooleanSetting autoOpenGUISetting;
  setting: private final DoubleSetting variationSetting;
  setting: public static final BooleanSetting ignoreOffhandSetting;
  setting: public static DoubleSetting getVariationSetting(HoverTotemModule hoverTotemModule) {
  setting: delayMSSetting = new DoubleRangeSetting("Delay (MS)", 1.0, (1000.0), (200.0), 400.0, (0.5));
  setting: ignoreOffhandSetting = new BooleanSetting("Ignore Offhand", false);
  setting: autoOpenGUISetting = new BooleanSetting("Auto Open GUI", true);
  setting: this.baseDelaySetting = new DoubleSetting("Base Delay", (50.0), 1000.0, (200.0), 1.0);
  setting: this.variationSetting = new DoubleSetting("Variation", (10.0), 1000.0, 150.0, (1.0));
  setting: this.sDThresholdSetting = new DoubleSetting("SD Threshold", (1.0), (500.0), 80.0, 1.0);
- hooks: onDisable, onEnable

## docs/porting/mochi/HudEditorModule.java (393 bytes, 19 lines)
- class: HudEditorModule extends Module
- super-name: 'Hud Editor' args-tail: , "Opens the HUD editor to reposition HUD elements", -1, ModuleCategory.CLIENT
- hooks: onEnable

## docs/porting/mochi/InstaCartModule.java (61579 bytes, 1510 lines)
- class: InstaCartModule extends Module
- super-name: 'InstaCart' args-tail: , "Places a rail and TNT minecart in the path of your Flame arrow, with optional cover", ModuleCategory.COMBAT
  setting: private final BooleanSetting safeModeSetting;
  setting: private final BooleanSetting autoReleaseSetting;
  setting: private final DoubleSetting releaseChargeSetting;
  setting: private final DoubleSetting doubleSetting;
  setting: private final DoubleSetting releaseMarginSetting;
  setting: private final BooleanSetting safeFallbackSetting;
  setting: this.aimModeSetting = new ChoiceSetting("Aim Mode", "Silent", stringArray);
  setting: this.doubleSetting = new LegacyRotationSpeedSetting(this, "Rotation Speed", (1.0), 10.0, (10.0), (1.0));
  setting: this.safeModeSetting = new BooleanSetting("Safe Mode", false);
  setting: this.safeFallbackSetting = new BooleanSetting("Safe Fallback", true);
  setting: this.autoReleaseSetting = new BooleanSetting("Auto Release", false);
  setting: this.releaseChargeSetting = new DoubleSetting("Release Charge", (10.0), 100.0, 100.0, 1.0);
  setting: this.releaseMarginSetting = new DoubleSetting("Release Margin", 0.0, (3.0), (1.0), (1.0));
  setting: public static DoubleSetting getReleaseChargeSetting(InstaCartModule instaCartModule) {
  setting: public static BooleanSetting getSafeModeSetting(InstaCartModule instaCartModule) {
  setting: public static BooleanSetting getAutoReleaseSetting(InstaCartModule instaCartModule) {
- hooks: onDisable, onEnable

## docs/porting/mochi/JumpCirclesModule.java (15281 bytes, 328 lines)
- class: JumpCirclesModule extends Module
- super-name: 'Jump Circles' args-tail: , "A burst of 3D light with bloom where you jump", -1, ModuleCategory.RENDER
  setting: private final ChoiceSetting modeSetting = new ChoiceSetting("Mode", "Burst", "Burst", "Water");
  setting: private final BooleanSetting sparksSetting;
  setting: private final DoubleSetting bloomStrengthSetting;
  setting: private final BooleanSetting energyPillarSetting;
  setting: private final BooleanSetting embersSetting;
  setting: private final DoubleSetting groundOffsetSetting;
  setting: private final DoubleSetting pillarHeightSetting;
  setting: private final DoubleSetting shockwavesSetting;
  setting: private final DoubleSetting bloomRadiusSetting;
  setting: private final ColorSetting customColorSetting;
  setting: private final BooleanSetting bloomSetting;
  setting: private final BooleanSetting magicCircleSetting;
  setting: private final DoubleSetting intensitySetting;
  setting: private final ChoiceSetting colorModeSetting = new ChoiceSetting("Color Mode", "White", "White", "Mochi Theme", "Custom", "Rainbow");
  setting: private final DoubleSetting durationSSetting;
  setting: private final DoubleSetting sizeSetting;
  setting: private final BooleanSetting throughWallsSetting;
  setting: private final DoubleSetting sparkCountSetting;
  setting: this.customColorSetting = new ColorSetting("Custom Color", new Color(230, 240, 255));
  setting: this.sizeSetting = new DoubleSetting("Size", 0.5, 2.5, 1.15, 0.05);
  setting: this.durationSSetting = new DoubleSetting("Duration (s)", 0.6, 3.0, 1.4, 0.05);
  setting: this.intensitySetting = new DoubleSetting("Intensity", 0.4, 2.0, 1.0, 0.05);
  setting: this.magicCircleSetting = new BooleanSetting("Magic Circle", true);
  setting: this.shockwavesSetting = new DoubleSetting("Shockwaves", 0.0, 3.0, 2.0, 1.0);
  setting: this.energyPillarSetting = new BooleanSetting("Energy Pillar", true);
  setting: this.pillarHeightSetting = new DoubleSetting("Pillar Height", 0.4, 3.5, 1.8, 0.05);
  setting: this.sparksSetting = new BooleanSetting("Sparks", true);
  setting: this.sparkCountSetting = new DoubleSetting("Spark Count", 8.0, 120.0, 48.0, 1.0);
  setting: this.embersSetting = new BooleanSetting("Embers", true);
  setting: this.bloomSetting = new BooleanSetting("Bloom", true);
  setting: this.bloomStrengthSetting = new DoubleSetting("Bloom Strength", 0.0, 3.0, 1.0, 0.05);
  setting: this.bloomRadiusSetting = new DoubleSetting("Bloom Radius", 0.5, 3.0, 1.0, 0.05);
  setting: this.groundOffsetSetting = new DoubleSetting("Ground Offset", 0.0, 1.0, 0.0, 0.01);
  setting: this.throughWallsSetting = new BooleanSetting("Through Walls", false);
- hooks: onDisable

## docs/porting/mochi/JumpResetModule.java (7122 bytes, 215 lines)
- class: JumpResetModule extends Module
- super-name: 'Jump Reset' args-tail: , "Jumps when a player's hit lands to turn knockback into height", ModuleCategory.MOVEMENT
  setting: private final DoubleSetting chanceSetting;
  setting: private final BooleanSetting randomizationSetting;
  setting: public static BooleanSetting getRandomizationSetting(JumpResetModule jumpResetModule) {
  setting: this.chanceSetting = new DoubleSetting("Chance %", (0.0), 100.0, 100.0, 1.0);
  setting: this.randomizationSetting = new BooleanSetting("Randomization", true);
  setting: this.delayMsSetting = new DoubleRangeSetting("Delay (ms)", (0.0), (1000.0), 0.0, 0.0, 1.0);
  setting: public static DoubleSetting getChanceSetting(JumpResetModule jumpResetModule) {
- hooks: onDisable

## docs/porting/mochi/KeyAnchorModule.java (9762 bytes, 305 lines)
- class: KeyAnchorModule extends Module
- super-name: 'Key Anchor' args-tail: , "Automatically places and explodes respawn anchors for PvP", -1, ModuleCategory.COMBAT
  setting: private final DoubleSetting delayMSSetting;
  setting: private final DoubleSetting restoreDelayMsSetting;
  setting: this.activationKeySetting = new KeybindSetting("Activation Key", 88, false);
  setting: this.delayMSSetting = new DoubleSetting("Delay (MS)", (1.0), (500.0), (50.0), 1.0);
  setting: this.restoreDelayMsSetting = new DoubleSetting("Restore Delay (ms)", (0.0), (1000.0), (100.0), 1.0);
- hooks: onDisable, onEnable

## docs/porting/mochi/KeyBindsModule.java (8772 bytes, 189 lines)
- class: KeyBindsModule extends Module
- super-name: 'Key Binds' args-tail: , "Lists every module with a bound key", -1, ModuleCategory.RENDER
  setting: private final BooleanSetting headerSetting;
  setting: private final BooleanSetting onlyEnabledSetting = new BooleanSetting("Only Enabled", false);
  setting: private final DoubleSetting bGAlphaSetting;
  setting: private final DoubleSetting paddingSetting;
  setting: private final BooleanSetting mouseBindsSetting = new BooleanSetting("Mouse Binds", true);
  setting: private final DoubleSetting sizeSetting;
  setting: private final BooleanSetting shadowSetting;
  setting: private final BooleanSetting camoSetting;
  setting: this.headerSetting = new BooleanSetting("Header", true);
  setting: this.sortSetting = new ChoiceSetting("Sort", "Name", "Name", "Key");
  setting: this.sizeSetting = new DoubleSetting("Size", 7.0, 24.0, 15.0, 1.0);
  setting: this.paddingSetting = new DoubleSetting("Padding", 2.0, 14.0, 7.0, 1.0);
  setting: this.bGAlphaSetting = new DoubleSetting("BG Alpha", 0.0, 255.0, 163.0, 5.0);
  setting: this.shadowSetting = new BooleanSetting("Shadow", false);
  setting: this.camoSetting = new BooleanSetting("Camo", false);

## docs/porting/mochi/KeyLavaModule.java (7076 bytes, 248 lines)
- class: KeyLavaModule extends Module
- super-name: 'Key Lava' args-tail: , "Places lava bucket and picks it back up in a 2-tick cycle", -1, ModuleCategory.COMBAT
  setting: private final DoubleSetting restoreDelayMsSetting;
  setting: this.activationKeySetting = new KeybindSetting("Activation Key", 76, false);
  setting: this.restoreDelayMsSetting = new DoubleSetting("Restore Delay (ms)", 0.0, 1000.0, 100.0, 1.0);
- hooks: onDisable, onEnable

## docs/porting/mochi/KeyPearlModule.java (6483 bytes, 204 lines)
- class: KeyPearlModule extends Module
- super-name: 'Key Pearl' args-tail: , "Swaps to and throws a pearl, then swaps back.", ModuleCategory.MOVEMENT
  setting: private final BooleanSetting randomizationSetting = new BooleanSetting("Randomization", false);
  setting: this.randomDelayMsSetting = new DoubleRangeSetting("Random Delay (ms)", 0.0, (500.0), 0.0, 25.0, 1.0);
- hooks: onDisable, onEnable

## docs/porting/mochi/KeystrokesModule.java (11137 bytes, 245 lines)
- class: KeystrokesModule extends Module
- super-name: 'Keystrokes' args-tail: , "Movement keys and mouse buttons as they are pressed", -1, ModuleCategory.RENDER
  setting: private final BooleanSetting mouseSetting = new BooleanSetting("Mouse", true);
  setting: private final DoubleSetting paddingSetting;
  setting: private final BooleanSetting spaceSetting = new BooleanSetting("Space", true);
  setting: private final DoubleSetting scaleSetting;
  setting: private final DoubleSetting bGAlphaSetting;
  setting: private final BooleanSetting shadowSetting;
  setting: private final BooleanSetting arrowKeysSetting;
  setting: private final BooleanSetting cPSSetting = new BooleanSetting("CPS", true);
  setting: private final BooleanSetting camoSetting;
  setting: this.arrowKeysSetting = new BooleanSetting("Arrow Keys", false);
  setting: this.scaleSetting = new DoubleSetting("Scale", 0.6, 2.6, 1.4, 0.05);
  setting: this.paddingSetting = new DoubleSetting("Padding", 1.0, 10.0, 5.0, 1.0);
  setting: this.bGAlphaSetting = new DoubleSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);
  setting: this.shadowSetting = new BooleanSetting("Shadow", true);
  setting: this.camoSetting = new BooleanSetting("Camo", false);

## docs/porting/mochi/KnockbackDisplaceModule.java (56483 bytes, 1577 lines)
- class: KnockbackDisplaceModule extends Module
  setting: private final DoubleSetting customOffsetSetting;
  setting: private final BooleanSetting hideFlickSetting;
  setting: private final DoubleSetting predictionTicksSetting;
  setting: private final DoubleSetting holdTicksSetting;
  setting: private final BooleanSetting powderSnowSetting;
  setting: private final BooleanSetting fireAndCampfiresSetting;
  setting: private final DoubleSetting smoothnessSetting;
  setting: private final BooleanSetting cobwebsSetting;
  setting: private final BooleanSetting kBHitSetting;
  setting: private final BooleanSetting waitForChargeSetting;
  setting: private final BooleanSetting spearReachSetting;
  setting: private final BooleanSetting voidSetting;
  setting: private final BooleanSetting contactHazardsSetting;
  setting: private final BooleanSetting lavaSetting;
  setting: private final BooleanSetting damagingFallsSetting;
  setting: private final DoubleSetting flickSpeedSetting;
  setting: private final BooleanSetting weaponOnlySetting;
  setting: public static BooleanSetting getVoidSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
  setting: public static BooleanSetting getWeaponOnlySetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
  setting: public static BooleanSetting getContactHazardsSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
  setting: public static BooleanSetting getCobwebsSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
  setting: public static DoubleSetting getHoldTicksSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
  setting: public static BooleanSetting getSpearReachSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
  setting: public static BooleanSetting getPowderSnowSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
  setting: this.triggerSetting = new ChoiceSetting("Trigger", "On Attack", "On Attack", "On Key");
  setting: this.activationKeySetting = new KeybindSetting("Activation Key", -1, false);
  setting: this.directionSetting = new ChoiceSetting("Direction", "Backward", stringArray);
  setting: this.customOffsetSetting = new DoubleSetting("Custom Offset", ((-180.0)), 180.0, 135.0, (1.0));
  setting: this.rotationSetting = new ChoiceSetting("Rotation", "Silent", stringArray2);
  setting: this.flickSpeedSetting = new DoubleSetting("Flick Speed", (360.0), 3600.0, 1440.0, 30.0);
  setting: this.smoothnessSetting = new DoubleSetting("Smoothness", (0.0), (0.9), (0.5), (0.05));
  setting: this.kBHitSetting = new BooleanSetting("KB Hit", true);
  setting: this.hideFlickSetting = new BooleanSetting("Hide Flick", false);
  setting: this.spearReachSetting = new BooleanSetting("Spear Reach", false);
  setting: this.waitForChargeSetting = new BooleanSetting("Wait For Charge", true);
  setting: this.holdTicksSetting = new DoubleSetting("Hold Ticks", (0.0), (10.0), 2.0, 1.0);
  setting: this.weaponOnlySetting = new BooleanSetting("Weapon Only", true);
  setting: this.smartPrioritySetting = new ChoiceSetting("Smart Priority", "Balanced", stringArray3);
  setting: this.predictionTicksSetting = new DoubleSetting("Prediction Ticks", 0.0, 4.0, 1.0, 1.0);
  setting: this.voidSetting = new BooleanSetting("Void", true);
  setting: this.damagingFallsSetting = new BooleanSetting("Damaging Falls", true);
  setting: this.cobwebsSetting = new BooleanSetting("Cobwebs", true);
  setting: this.lavaSetting = new BooleanSetting("Lava", true);
  setting: this.fireAndCampfiresSetting = new BooleanSetting("Fire And Campfires", true);
  setting: this.contactHazardsSetting = new BooleanSetting("Contact Hazards", true);
  setting: this.powderSnowSetting = new BooleanSetting("Powder Snow", true);
  setting: public static BooleanSetting getWaitForChargeSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
  setting: public static DoubleSetting getFlickSpeedSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
  setting: public static BooleanSetting getDamagingFallsSetting(KnockbackDisplaceModule knockbackDisplaceModule2) {
- hooks: onDisable, onEnable

## docs/porting/mochi/LungeSwapModule.java (11092 bytes, 346 lines)
- class: LungeSwapModule extends Module
- super-name: 'Lunge Swap' args-tail: , "Swaps to the lunge spear and attacks via an activation key", -1, ModuleCategory.COMBAT
  setting: private final BooleanSetting holdToLungeSetting;
  setting: private final BooleanSetting swapBackToSlotSetting;
  setting: private final BooleanSetting swapBackSetting;
  setting: public static BooleanSetting getSwapBackSetting(LungeSwapModule lungeSwapModule) {
  setting: public static BooleanSetting getHoldToLungeSetting(LungeSwapModule lungeSwapModule) {
  setting: this.modeSetting = new ChoiceSetting("Mode", "Legit", "Legit", "Blatant");
  setting: this.activationKeySetting = new KeybindSetting("Activation Key", 86, false);
  setting: this.swapBackSetting = new BooleanSetting("Swap Back", true);
  setting: this.swapBackToSlotSetting = new BooleanSetting("Swap Back To Slot", false);
  setting: this.swapBackSlotSetting = new HotbarSlotSetting("Swap Back Slot", 1);
  setting: this.holdToLungeSetting = new BooleanSetting("Hold To Lunge", false);
- hooks: onDisable, onEnable

## docs/porting/mochi/Module.java (5208 bytes, 204 lines)
- class: Module extends -
  setting: this.keybind = new KeybindSetting("Keybind", keyCode2, true);
- hooks: onDisable, onEnable

## docs/porting/mochi/ModuleCategory.java (923 bytes, 43 lines)

## docs/porting/mochi/ModuleManager.java (6474 bytes, 193 lines)
- class: ModuleManager extends -

## docs/porting/mochi/MouseTweaksModule.java (26396 bytes, 756 lines)
- class: MouseTweaksModule extends Module
- super-name: 'Mouse Tweaks' args-tail: , "Adds Mouse Tweaks inventory controls", ModuleCategory.PLAYER
  setting: private final BooleanSetting lMBTweakWithoutItemSetting;
  setting: private final BooleanSetting lMBTweakWithItemSetting;
  setting: private final BooleanSetting wheelTweakSetting;
  setting: private final BooleanSetting rMBTweakSetting;
  setting: this.rMBTweakSetting = new BooleanSetting("RMB Tweak", true);
  setting: this.lMBTweakWithItemSetting = new BooleanSetting("LMB Tweak With Item", true);
  setting: this.lMBTweakWithoutItemSetting = new BooleanSetting("LMB Tweak Without Item", true);
  setting: this.wheelTweakSetting = new BooleanSetting("Wheel Tweak", true);
  setting: this.wheelSearchOrderSetting = new ChoiceSetting("Wheel Search Order", "Last to First", "First to Last", "Last to First");
  setting: this.wheelScrollDirectionSetting = new ChoiceSetting("Wheel Scroll Direction", "Normal", stringArray);
  setting: this.scrollItemScalingSetting = new ChoiceSetting("Scroll Item Scaling", "Proportional", stringArray2);
  setting: public static BooleanSetting getLMBTweakWithoutItemSetting(MouseTweaksModule mouseTweaksModule) {
  setting: public static BooleanSetting getWheelTweakSetting(MouseTweaksModule mouseTweaksModule) {
  setting: public static BooleanSetting getRMBTweakSetting(MouseTweaksModule mouseTweaksModule) {
- hooks: onDisable

## docs/porting/mochi/NameTagsModule.java (11438 bytes, 237 lines)
- class: NameTagsModule extends Module
- super-name: 'Name Tags' args-tail: , "Cleaner name plates with health and distance", -1, ModuleCategory.RENDER
  setting: private final DoubleSetting rangeSetting;
  setting: private final DoubleSetting scaleSetting;
  setting: private final ColorSetting customColorSetting;
  setting: private final DoubleSetting fontSizeSetting;
  setting: private final BooleanSetting showSelfSetting;
  setting: private final DoubleSetting paddingSetting;
  setting: private final ColorSetting friendColorSetting;
  setting: private final BooleanSetting playersSetting = new BooleanSetting("Players", true);
  setting: private final BooleanSetting mobsSetting = new BooleanSetting("Mobs", false);
  setting: private final BooleanSetting healthSetting;
  setting: private final BooleanSetting backgroundSetting;
  setting: private final DoubleSetting bGAlphaSetting;
  setting: private final BooleanSetting distanceSetting;
  setting: private final BooleanSetting healthBarSetting;
  setting: private final BooleanSetting scaleWithDistanceSetting;
  setting: this.showSelfSetting = new BooleanSetting("Show Self", false);
  setting: this.healthSetting = new BooleanSetting("Health", true);
  setting: this.distanceSetting = new BooleanSetting("Distance", true);
  setting: this.healthBarSetting = new BooleanSetting("Health Bar", true);
  setting: this.backgroundSetting = new BooleanSetting("Background", true);
  setting: this.bGAlphaSetting = new DoubleSetting("BG Alpha", 0.0, 255.0, 130.0, 5.0);
  setting: this.fontSizeSetting = new DoubleSetting("Font Size", 7.0, 24.0, 13.0, 1.0);
  setting: this.paddingSetting = new DoubleSetting("Padding", 1.0, 8.0, 3.0, 1.0);
  setting: this.scaleSetting = new DoubleSetting("Scale", 0.6, 2.0, 1.25, 0.05);
  setting: this.rangeSetting = new DoubleSetting("Range", 8.0, 256.0, 64.0, 4.0);
  setting: this.scaleWithDistanceSetting = new BooleanSetting("Scale With Distance", true);
  setting: this.colorModeSetting = new ChoiceSetting("Color Mode", "Health", "Health", "Theme", "Custom");
  setting: this.customColorSetting = new ColorSetting("Custom Color", new Color(255, 255, 255));
  setting: this.friendColorSetting = new ColorSetting("Friend Color", new Color(176, 96, 232));

## docs/porting/mochi/NickModule.java (3105 bytes, 84 lines)
- class: NickModule extends Module
- super-name: 'Nick' args-tail: , "Replaces your username in chat, nametags and the tab list.", ModuleCategory.PLAYER
  setting: private final BooleanSetting nickSetting = new BooleanSetting("Nick", false);
  setting: private final StringSetting nicknameSetting = new StringSetting("Nickname", ClientText.CLIENT_NAME.toString());
  setting: public static BooleanSetting getNickSetting(NickModule nickModule) {

## docs/porting/mochi/NoBreakDelayModule.java (1240 bytes, 32 lines)
- class: NoBreakDelayModule extends Module
- super-name: 'No Break Delay' args-tail: , "Removes the delay between breaking blocks.", ModuleCategory.PLAYER

## docs/porting/mochi/NoHurtCamModule.java (642 bytes, 25 lines)
- class: NoHurtCamModule extends Module
- super-name: 'No Hurt Cam' args-tail: , "Disables the camera tilt when you take damage.", ModuleCategory.PLAYER

## docs/porting/mochi/NoJumpDelayModule.java (522 bytes, 19 lines)
- class: NoJumpDelayModule extends Module
- super-name: 'No Jump Delay' args-tail: , "Removes the vanilla jump cooldown.", ModuleCategory.MOVEMENT

## docs/porting/mochi/NotificationsModule.java (16080 bytes, 303 lines)
- class: NotificationsModule extends Module
- super-name: 'Notifications' args-tail: , "Displays styled toggle notifications", ModuleCategory.RENDER
  setting: private final ChoiceSetting colorModeSetting = new ChoiceSetting("Color Mode", "Mochi Theme", "Mochi Theme", "Classic");
  setting: private final DoubleSetting transparencySetting;
  setting: private final DoubleSetting scaleSetting = new DoubleSetting("Scale", 0.8, 1.6, 1.0, 0.05);
  setting: private final BooleanSetting iconsSetting;
  setting: private final DoubleSetting cornerRadiusSetting = new DoubleSetting("Corner Radius", 2.0, 16.0, 5.0, 1.0);
  setting: private final BooleanSetting blurSetting;
  setting: private final BooleanSetting progressBarSetting;
  setting: this.transparencySetting = new DoubleSetting("Transparency", 40.0, 255.0, 158.0, 5.0);
  setting: this.blurSetting = new BooleanSetting("Blur", true);
  setting: this.progressBarSetting = new BooleanSetting("Progress Bar", false);
  setting: this.iconsSetting = new BooleanSetting("Icons", true);

## docs/porting/mochi/OutlineESPModule.java (11142 bytes, 222 lines)
- class: OutlineESPModule extends Module
- super-name: 'Outline ESP' args-tail: , "Glowing outlines with theme-tinted highlights", ModuleCategory.RENDER
  setting: private final BooleanSetting showPassivesSetting;
  setting: private final ColorSetting playerColorSetting;
  setting: private final DoubleSetting rangeSetting;
  setting: private final BooleanSetting showSelfSetting;
  setting: private final ColorSetting passiveColorSetting;
  setting: private final BooleanSetting highlightBracketsSetting;
  setting: private final ChoiceSetting colorModeSetting = new ChoiceSetting("Color Mode", "Mochi Theme", "Mochi Theme", "Per Type");
  setting: private final ColorSetting hostileColorSetting;
  setting: private final DoubleSetting bracketAlphaSetting;
  setting: private final BooleanSetting showHostilesSetting;
  setting: private final BooleanSetting teamCheckSetting;
  setting: this.showSelfSetting = new BooleanSetting("Show Self", false);
  setting: this.teamCheckSetting = new BooleanSetting("Team Check", false);
  setting: this.showPassivesSetting = new BooleanSetting("Show Passives", false);
  setting: this.showHostilesSetting = new BooleanSetting("Show Hostiles", false);
  setting: this.highlightBracketsSetting = new BooleanSetting("Highlight Brackets", true);
  setting: this.bracketAlphaSetting = new DoubleSetting("Bracket Alpha", 40.0, 255.0, 200.0, 5.0);
  setting: this.rangeSetting = new DoubleSetting("Range", 10.0, 200.0, 100.0, 5.0);
  setting: this.playerColorSetting = new ColorSetting("Player Color", new Color(255, 255, 255));
  setting: this.passiveColorSetting = new ColorSetting("Passive Color", new Color(0, 255, 0));
  setting: this.hostileColorSetting = new ColorSetting("Hostile Color", new Color(255, 0, 0));
- hooks: onDisable

## docs/porting/mochi/OutlinesModule.java (11857 bytes, 283 lines)
- class: OutlinesModule extends Module
- super-name: 'Outlines' args-tail: , "Shader outlines with glow and bloom around entities", ModuleCategory.RENDER
  setting: private final ChoiceSetting targetSetting = new ChoiceSetting("Target", "Players", "Players", "Mobs", "All");
  setting: private final DoubleSetting outerGlowSetting;
  setting: private final ColorSetting gradientColor3Setting;
  setting: private final DoubleSetting outlineWidthSetting;
  setting: private final DoubleSetting fillAlphaSetting;
  setting: private final DoubleSetting bloomStrengthSetting;
  setting: private final ColorSetting gradientColor4Setting;
  setting: private final BooleanSetting selfSetting = new BooleanSetting("Self", false);
  setting: private final BooleanSetting heldItemsSetting;
  setting: private final ColorSetting outlineColorSetting;
  setting: private final ColorSetting gradientColor2Setting;
  setting: private final DoubleSetting bloomRadiusSetting;
  setting: private final DoubleSetting chromaScaleSetting;
  setting: private final BooleanSetting fillSetting;
  setting: private final DoubleSetting innerGlowSetting;
  setting: private final ColorSetting fillColorSetting;
  setting: private final DoubleSetting chromaSpeedSetting;
  setting: private final BooleanSetting bloomSetting;
  setting: private final BooleanSetting itemEntitiesSetting;
  setting: private final ChoiceSetting modeSetting = new ChoiceSetting("Mode", "Solid", "Solid", "Gradient", "Chroma");
  setting: private final DoubleSetting innerBloomSetting;
  setting: private final BooleanSetting nonLivingSetting;
  setting: this.blendModeSetting = new ChoiceSetting("Blend Mode", "Alpha", "Alpha", "Additive");
  setting: this.outlineColorSetting = new ColorSetting("Outline Color", new Color(255, 255, 255, 255), true);
  setting: this.gradientColor2Setting = new ColorSetting("Gradient Color 2", new Color(255, 0, 0));
  setting: this.gradientColor3Setting = new ColorSetting("Gradient Color 3", new Color(0, 255, 0));
  setting: this.gradientColor4Setting = new ColorSetting("Gradient Color 4", new Color(0, 0, 255));
  setting: this.outlineWidthSetting = new DoubleSetting("Outline Width", 0.5, 10.0, 7.0, 0.5);
  setting: this.fillSetting = new BooleanSetting("Fill", true);
  setting: this.fillColorSetting = new ColorSetting("Fill Color", new Color(255, 255, 255, 128), true);
  setting: this.fillAlphaSetting = new DoubleSetting("Fill Alpha", 0.0, 1.0, 0.3, 0.01);
  setting: this.outerGlowSetting = new DoubleSetting("Outer Glow", 0.0, 30.0, 0.0, 0.5);
  setting: this.innerGlowSetting = new DoubleSetting("Inner Glow", 0.0, 30.0, 0.0, 0.5);
  setting: this.chromaSpeedSetting = new DoubleSetting("Chroma Speed", 0.1, 5.0, 1.0, 0.1);
  setting: this.chromaScaleSetting = new DoubleSetting("Chroma Scale", 0.1, 3.0, 0.5, 0.05);
  setting: this.bloomSetting = new BooleanSetting("Bloom", true);
  setting: this.bloomStrengthSetting = new DoubleSetting("Bloom Strength", 0.0, 3.0, 1.0, 0.05);
  setting: this.bloomRadiusSetting = new DoubleSetting("Bloom Radius", 0.5, 3.0, 1.0, 0.05);
  setting: this.innerBloomSetting = new DoubleSetting("Inner Bloom", 0.0, 2.0, 1.0, 0.05);
  setting: this.itemEntitiesSetting = new BooleanSetting("Item Entities", false);
  setting: this.heldItemsSetting = new BooleanSetting("Held Items", false);
  setting: this.nonLivingSetting = new BooleanSetting("Non Living", false);
- hooks: onDisable, onEnable

## docs/porting/mochi/PearlCatchModule.java (7067 bytes, 202 lines)
- class: PearlCatchModule extends Module
- super-name: 'Pearl Catch' args-tail: , "Throws a pearl where you look and catches it mid-air with an aimed wind charge.", ModuleCategory.MOVEMENT
  setting: private final BooleanSetting swapBackSetting;
  setting: private final BooleanSetting silentAimSetting;
  setting: this.activationKeySetting = new KeybindSetting("Activation Key", -1, false);
  setting: this.modeSetting = new ChoiceSetting("Mode", "Predict", stringArray);
  setting: this.silentAimSetting = new BooleanSetting("Silent Aim", true);
  setting: this.flickSpeedSetting = new DecimalSetting("Flick Speed", 60.0, 5.0, (180.0), 0);
  setting: this.minDelaySetting = new DecimalSetting("Min Delay", (1.0), 1.0, 5.0, 0);
  setting: this.maxDelaySetting = new DecimalSetting("Max Delay", 6.0, 1.0, 10.0, 0);
  setting: this.spawnWaitSetting = new DecimalSetting("Spawn Wait", 2.0, (0.0), (4.0), 0);
  setting: this.maxCatchTimeSetting = new DecimalSetting("Max Catch Time", 40.0, (5.0), 60.0, 0);
  setting: this.minConfidenceSetting = new DecimalSetting("Min Confidence", (50.0), 0.0, (100.0), 0);
  setting: this.swapBackSetting = new BooleanSetting("Swap Back", true);
- hooks: onDisable

## docs/porting/mochi/PearlSwitchModule.java (8339 bytes, 257 lines)
- class: PearlSwitchModule extends Module
- super-name: 'Pearl Switch' args-tail: , "Right click with a sword or totem to swap to a pearl, throw it, then swap back.", ModuleCategory.MOVEMENT
  setting: private final BooleanSetting swordSetting = new BooleanSetting("Sword", true);
  setting: private final BooleanSetting totemSetting = new BooleanSetting("Totem", true);
  setting: public static BooleanSetting getTotemSetting(PearlSwitchModule pearlSwitchModule) {
  setting: this.randomizationMsSetting = new DoubleRangeSetting("Randomization (ms)", (0.0), (100.0), 0.0, (10.0), 1.0);
- hooks: onDisable, onEnable

## docs/porting/mochi/PotRefillModule.java (42488 bytes, 1193 lines)
- class: PotRefillModule extends Module
- super-name: 'Pot Refill' args-tail: , "Refills potions and totems into your imported hotbar pattern", ModuleCategory.PLAYER
  setting: private final DoubleSetting healingThresholdSetting;
  setting: private final DoubleSetting cursorSpeedSetting;
  setting: private final BooleanSetting strictTickPacingSetting;
  setting: private final BooleanSetting autoRefillSetting;
  setting: private final BooleanSetting restoreTotemsSetting;
  setting: private final HotbarPatternSetting hotbarPatternSetting = new HotbarPatternSetting("Hotbar Pattern");
  setting: private final BooleanSetting healingFallbackSetting;
  setting: public static DoubleSetting getHealingThresholdSetting(PotRefillModule potRefillModule) {
  setting: this.modeSetting = new ChoiceSetting("Mode", "Legit", stringArray);
  setting: this.refillMethodSetting = new ChoiceSetting("Refill Method", "Hotbar Keys", "Hotbar Keys", "Pickup");
  setting: this.cursorSpeedSetting = new DoubleSetting("Cursor Speed", 1.0, 100.0, (75.0), 1.0);
  setting: this.clickDelayMsSetting = new DoubleRangeSetting("Click Delay (ms)", (0.0), (400.0), (5.0), 25.0, 1.0);
  setting: this.strictTickPacingSetting = new BooleanSetting("Strict Tick Pacing", true);
  setting: this.restoreTotemsSetting = new BooleanSetting("Restore Totems", true);
  setting: this.healingFallbackSetting = new BooleanSetting("Healing Fallback", true);
  setting: this.autoRefillSetting = new BooleanSetting("Auto Refill", true);
  setting: this.healingThresholdSetting = new DoubleSetting("Healing Threshold", (1.0), 9.0, (3.0), (1.0));
  setting: this.refillKeySetting = new KeybindSetting("Refill Key", -1, false);
- hooks: onDisable, onEnable

## docs/porting/mochi/PotionsModule.java (9891 bytes, 230 lines)
- class: PotionsModule extends Module
- super-name: 'Potions' args-tail: , "Active effects with timers", -1, ModuleCategory.RENDER
  setting: private final BooleanSetting shadowSetting;
  setting: private final DoubleSetting paddingSetting;
  setting: private final BooleanSetting durationBarSetting;
  setting: private final DoubleSetting sizeSetting;
  setting: private final BooleanSetting durationSetting = new BooleanSetting("Duration", true);
  setting: private final BooleanSetting colourMarkSetting;
  setting: private final BooleanSetting camoSetting;
  setting: private final DoubleSetting bGAlphaSetting;
  setting: private final BooleanSetting headerSetting;
  setting: private final BooleanSetting amplifierSetting = new BooleanSetting("Amplifier", true);
  setting: this.colourMarkSetting = new BooleanSetting("Colour Mark", true);
  setting: this.durationBarSetting = new BooleanSetting("Duration Bar", true);
  setting: this.headerSetting = new BooleanSetting("Header", true);
  setting: this.sortSetting = new ChoiceSetting("Sort", "Duration", "Duration", "Name");
  setting: this.sizeSetting = new DoubleSetting("Size", 7.0, 18.0, 8.0, 0.5);
  setting: this.paddingSetting = new DoubleSetting("Padding", 2.0, 14.0, 8.0, 1.0);
  setting: this.bGAlphaSetting = new DoubleSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);
  setting: this.shadowSetting = new BooleanSetting("Shadow", true);
  setting: this.camoSetting = new BooleanSetting("Camo", false);

## docs/porting/mochi/ReBuffNotifierModule.java (4623 bytes, 144 lines)
- class: ReBuffNotifierModule extends Module
- super-name: 'Re-buff Notifier' args-tail: , "Plays a sound when speed or strength effects expire", -1, ModuleCategory.PLAYER
  setting: private final BooleanSetting showNotificationSetting;
  setting: private final DoubleSetting volumeSetting;
  setting: private final BooleanSetting soundAlertSetting;
  setting: public static DoubleSetting getVolumeSetting(ReBuffNotifierModule reBuffNotifierModule) {
  setting: this.soundAlertSetting = new BooleanSetting("Sound Alert", true);
  setting: this.showNotificationSetting = new BooleanSetting("Show Notification", true);
  setting: this.volumeSetting = new DoubleSetting("Volume", 0.1F, 2.0, 1.0, 0.1F);
  setting: public static BooleanSetting getShowNotificationSetting(ReBuffNotifierModule reBuffNotifierModule) {
- hooks: onDisable, onEnable

## docs/porting/mochi/RightClickShieldModule.java (12096 bytes, 378 lines)
- class: RightClickShieldModule extends Module
- super-name: 'RightClickShield' args-tail: , "Raises hotbar shield when right-clicking with a weapon", ModuleCategory.COMBAT
  setting: private final DoubleSetting delaySetting;
  setting: this.weaponTypeSetting = new ChoiceSetting("Weapon Type", "Both", stringArray);
  setting: this.delaySetting = new DoubleSetting("Delay", (0.0), (100.0), 0.0, 5.0);
- hooks: onDisable, onDisconnect, onEnable, onTick, onWorldChange

## docs/porting/mochi/ScaffoldModule.java (117427 bytes, 3228 lines)
- class: ScaffoldModule extends Module
- super-name: 'Scaffold' args-tail: , "Places blocks under your path so you can walk, sprint and telly across gaps", ModuleCategory.MOVEMENT
  setting: private final BooleanSetting diagonalTellySetting;
  setting: private final DoubleSetting iceMotionThresholdSetting;
  setting: private final DoubleSetting longTurnDelaySetting;
  setting: private final DoubleSetting edgeDistanceSetting;
  setting: private final BooleanSetting movementFixSetting;
  setting: private final BooleanSetting restoreSlotSetting;
  setting: private final BooleanSetting autoJumpSetting;
  setting: private final BooleanSetting tellyOnlyHoldingJumpSetting;
  setting: private final BooleanSetting pauseJumpWithBoostSetting;
  setting: private final StringSetting blockListSetting;
  setting: private final DoubleSetting placeDelaySetting;
  setting: private final DoubleSetting rotationSpeedSetting;
  setting: private final BooleanSetting keepYSetting;
  setting: private final DoubleSetting smoothingSetting;
  setting: private final DoubleSetting humanizationSetting;
  setting: private final BooleanSetting edgeSneakSetting;
  setting: private final BooleanSetting keepYHoldingUseSetting;
  setting: private final BooleanSetting blockCounterSetting;
  setting: private final BooleanSetting diagnosticsSetting;
  setting: private final BooleanSetting placementPreviewSetting;
  setting: private final DoubleSetting shortTurnDelaySetting;
  setting: private final DoubleSetting lowStockSetting;
  setting: private final DoubleSetting maxPlacesPerSecondSetting;
  setting: private final DoubleSetting sneakReleaseSetting;
  setting: private final BooleanSetting silentItemDisplaySetting;
  setting: public static BooleanSetting getMovementFixSetting(ScaffoldModule scaffoldModule) {
  setting: public static StringSetting getBlockListSetting(ScaffoldModule scaffoldModule) {
  setting: public static BooleanSetting getRestoreSlotSetting(ScaffoldModule scaffoldModule) {
  setting: public static BooleanSetting getBlockCounterSetting(ScaffoldModule scaffoldModule) {
  setting: public static DoubleSetting getRotationSpeedSetting(ScaffoldModule scaffoldModule) {
  setting: public static DoubleSetting getPlaceDelaySetting(ScaffoldModule scaffoldModule) {
  setting: public static BooleanSetting getAutoJumpSetting(ScaffoldModule scaffoldModule) {
  setting: this.modeSetting = new ChoiceSetting("Mode", "Normal", stringArray);
  setting: this.tellyStyleSetting = new ChoiceSetting("Telly Style", "Short", stringArray);
  setting: this.shortTurnDelaySetting = new DoubleSetting("Short Turn Delay", (0.0), (6.0), 1.0, 1.0);
  setting: this.longTurnDelaySetting = new DoubleSetting("Long Turn Delay", 1.0, (10.0), 4.0, 1.0);
  setting: this.tellyOnlyHoldingJumpSetting = new BooleanSetting("Telly Only Holding Jump", false);
  setting: this.diagonalTellySetting = new BooleanSetting("Diagonal Telly", false);
  setting: this.autoJumpSetting = new BooleanSetting("Auto Jump", true);
  setting: this.pauseJumpWithBoostSetting = new BooleanSetting("Pause Jump With Boost", false);
  setting: this.keepYSetting = new BooleanSetting("Keep Y", true);
  setting: this.keepYModeSetting = new ChoiceSetting("Keep Y Mode", "Always", "Always", "Adaptive");
  setting: this.keepYHoldingUseSetting = new BooleanSetting("Keep Y Holding Use", false);
  setting: this.rotationSetting = new ChoiceSetting("Rotation", "Silent", stringArray);
  setting: this.rotationSpeedSetting = new DoubleSetting("Rotation Speed", (180.0), 3600.0, (1800.0), 30.0);
  setting: this.smoothingSetting = new DoubleSetting("Smoothing", (0.0), 0.9, 0.35, 0.05);
  setting: this.humanizationSetting = new DoubleSetting("Humanization", 0.0, 100.0, (50.0), 1.0);
  setting: this.movementFixSetting = new BooleanSetting("Movement Fix", true);
  setting: this.sprintSetting = new ChoiceSetting("Sprint", "Auto", stringArray);
  setting: this.placeDelaySetting = new DoubleSetting("Place Delay", (0.0), 5.0, (0.0), (1.0));
  setting: this.maxPlacesPerSecondSetting = new DoubleSetting("Max Places Per Second", 4.0, 20.0, 8.0, 1.0);
  setting: this.swingSetting = new ChoiceSetting("Swing", "Visible", "Visible", "Hidden");
  setting: this.blocksSetting = new ChoiceSetting("Blocks", "Safe", stringArray);
  setting: this.blockListSetting = new StringSetting("Block List", "minecraft:cobblestone, minecraft:stone");
  setting: this.iceSetting = new ChoiceSetting("Ice", "Off", stringArray);
  setting: this.iceMotionThresholdSetting = new DoubleSetting("Ice Motion Threshold", (0.0), (0.5), 0.08, 0.01);
  setting: this.silentItemDisplaySetting = new BooleanSetting("Silent Item Display", false);
  setting: this.restoreSlotSetting = new BooleanSetting("Restore Slot", true);
  setting: this.edgeSneakSetting = new BooleanSetting("Edge Sneak", false);
  setting: this.edgeDistanceSetting = new DoubleSetting("Edge Distance", 0.05, (0.6), (0.2), (0.05));
  setting: this.sneakReleaseSetting = new DoubleSetting("Sneak Release", 0.0, 10.0, 2.0, (1.0));
  setting: this.blockCounterSetting = new BooleanSetting("Block Counter", true);
  setting: this.lowStockSetting = new DoubleSetting("Low Stock", (4.0), 64.0, 16.0, 1.0);
  setting: this.placementPreviewSetting = new BooleanSetting("Placement Preview", true);
  setting: this.diagnosticsSetting = new BooleanSetting("Diagnostics", false);
  setting: public static DoubleSetting getHumanizationSetting(ScaffoldModule scaffoldModule) {
  setting: public static DoubleSetting getShortTurnDelaySetting(ScaffoldModule scaffoldModule) {
  setting: public static BooleanSetting getDiagonalTellySetting(ScaffoldModule scaffoldModule) {
  setting: public static DoubleSetting getLowStockSetting(ScaffoldModule scaffoldModule) {
  setting: public static BooleanSetting getSilentItemDisplaySetting(ScaffoldModule scaffoldModule) {
  setting: public static DoubleSetting getSmoothingSetting(ScaffoldModule scaffoldModule) {
  setting: public static DoubleSetting getLongTurnDelaySetting(ScaffoldModule scaffoldModule) {
  setting: public static BooleanSetting getEdgeSneakSetting(ScaffoldModule scaffoldModule) {
  setting: public static BooleanSetting getPauseJumpWithBoostSetting(ScaffoldModule scaffoldModule) {
- hooks: onDisable, onEnable

## docs/porting/mochi/SelfDestructModule.java (1083 bytes, 33 lines)
- class: SelfDestructModule extends Module
- super-name: 'Self Destruct' args-tail: , "Removes every client trace without closing the game", -1, ModuleCategory.CLIENT
  setting: private final BooleanSetting wipeConfigSetting = new BooleanSetting("Wipe Config", true);
  setting: private final BooleanSetting deleteJarSetting;
  setting: public static BooleanSetting getDeleteJarSetting(SelfDestructModule selfDestructModule) {
  setting: public static BooleanSetting getWipeConfigSetting(SelfDestructModule selfDestructModule) {
  setting: this.deleteJarSetting = new BooleanSetting("Delete Jar", true);
- hooks: onEnable

## docs/porting/mochi/SilentSafeAnchorModule.java (37760 bytes, 1017 lines)
- class: SilentSafeAnchorModule extends AnchorModule
- super-name: 'Silent Safe Anchor' args-tail: , "Charges, shields and explodes your anchors on a silent look", 0.0
  setting: private final DoubleSetting cooldownMsSetting;
  setting: private final DoubleSetting rotationSpeedSetting;
  setting: private final BooleanSetting silentSwapSetting;
  setting: private final BooleanSetting glowstoneShieldSetting;
  setting: private final DoubleSetting shieldDelayMsSetting;
  setting: private final DoubleSetting shieldTimeoutMsSetting;
  setting: public static BooleanSetting getSilentSwapSetting(SilentSafeAnchorModule silentSafeAnchorModule) {
  setting: public static DoubleSetting getRotationSpeedSetting(SilentSafeAnchorModule silentSafeAnchorModule) {
  setting: public static BooleanSetting getGlowstoneShieldSetting(SilentSafeAnchorModule silentSafeAnchorModule) {
  setting: public static DoubleSetting getCooldownMsSetting(SilentSafeAnchorModule silentSafeAnchorModule) {
  setting: public static DoubleSetting getShieldTimeoutMsSetting(SilentSafeAnchorModule silentSafeAnchorModule) {
  setting: this.rotationSpeedSetting = new DoubleSetting("Rotation Speed", (180.0), (3600.0), (1800.0), (30.0));
  setting: this.glowstoneShieldSetting = new BooleanSetting("Glowstone Shield", true);
  setting: this.shieldDelayMsSetting = new DoubleSetting("Shield Delay (ms)", 0.0, (500.0), (0.0), 1.0);
  setting: this.shieldTimeoutMsSetting = new DoubleSetting("Shield Timeout (ms)", 50.0, (1000.0), 300.0, 10.0);
  setting: this.cooldownMsSetting = new DoubleSetting("Cooldown (ms)", (0.0), 1000.0, (0.0), (10.0));
  setting: this.silentSwapSetting = new BooleanSetting("Silent Swap", true);
- hooks: onDisable, onEnable

## docs/porting/mochi/SnapTapModule.java (5851 bytes, 150 lines)
- class: SnapTapModule extends Module
- super-name: 'Snap Tap' args-tail: , "Cancels opposing movement inputs instantly, like a Snap Tap keyboard", ModuleCategory.MOVEMENT
- hooks: onDisable

## docs/porting/mochi/SpearReachModule.java (3755 bytes, 101 lines)
- class: SpearReachModule extends Module
- super-name: 'Spear Reach' args-tail: , "Swaps to a hotbar spear and jabs enemies out to 4.5 blocks", ModuleCategory.COMBAT
  setting: private final DoubleSetting maxReachSetting;
  setting: private final BooleanSetting playersOnlySetting;
  setting: public static DoubleSetting getMaxReachSetting(SpearReachModule spearReachModule2) {
  setting: this.swapModeSetting = new ChoiceSetting("Swap Mode", "Normal", stringArray);
  setting: this.playersOnlySetting = new BooleanSetting("Players Only", true);
  setting: this.maxReachSetting = new DoubleSetting("Max Reach", (3.1), 4.5, 4.5, 0.1);
  setting: public static BooleanSetting getPlayersOnlySetting(SpearReachModule spearReachModule2) {

## docs/porting/mochi/SpeedModule.java (6146 bytes, 175 lines)
- class: SpeedModule extends Module
- super-name: 'Speed' args-tail: , "Builds momentum with elytra sprint-jumps", ModuleCategory.MOVEMENT
- hooks: onDisable

## docs/porting/mochi/SprintModule.java (1011 bytes, 33 lines)
- class: SprintModule extends Module
- super-name: 'Sprint' args-tail: , "Makes you automatically sprint", -1, ModuleCategory.MOVEMENT

## docs/porting/mochi/StatsModule.java (8802 bytes, 197 lines)
- class: StatsModule extends Module
- super-name: 'Stats' args-tail: , "Frame rate, ping and server readout", -1, ModuleCategory.RENDER
  setting: private final DoubleSetting paddingSetting;
  setting: private final BooleanSetting camoSetting;
  setting: private final BooleanSetting uppercaseSetting;
  setting: private final BooleanSetting pingSetting;
  setting: private final DoubleSetting bGAlphaSetting;
  setting: private final BooleanSetting statusDotSetting;
  setting: private final BooleanSetting shadowSetting;
  setting: private final BooleanSetting fPSSetting = new BooleanSetting("FPS", true);
  setting: private final BooleanSetting serverSetting;
  setting: private final DoubleSetting sizeSetting;
  setting: this.pingSetting = new BooleanSetting("Ping", true);
  setting: this.serverSetting = new BooleanSetting("Server", false);
  setting: this.uppercaseSetting = new BooleanSetting("Uppercase", true);
  setting: this.statusDotSetting = new BooleanSetting("Status Dot", true);
  setting: this.sizeSetting = new DoubleSetting("Size", 7.0, 24.0, 13.0, 0.5);
  setting: this.paddingSetting = new DoubleSetting("Padding", 2.0, 14.0, 8.0, 1.0);
  setting: this.bGAlphaSetting = new DoubleSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);
  setting: this.shadowSetting = new BooleanSetting("Shadow", true);
  setting: this.camoSetting = new BooleanSetting("Camo", false);

## docs/porting/mochi/SwingSpeedModule.java (426 bytes, 15 lines)
- class: SwingSpeedModule extends Module
- super-name: 'Swing Speed' args-tail: , "Modifies your swing speed", -1, ModuleCategory.RENDER
  setting: public static final DoubleSetting swingSpeedSetting = new DoubleSetting("Swing Speed", 1.0, 20.0, 12.0, 1.0);

## docs/porting/mochi/TargetESPModule.java (16596 bytes, 284 lines)
- class: TargetESPModule extends Module
- super-name: 'Target ESP' args-tail: , "Animated 3D halo ESP around targets", -1, ModuleCategory.RENDER
  setting: private final DoubleSetting heightOffsetSetting;
  setting: private final DoubleSetting orbSizeSetting;
  setting: private final BooleanSetting throughWallsSetting;
  setting: private final BooleanSetting cornerBracketsSetting;
  setting: private final DoubleSetting speedSetting;
  setting: private final DoubleSetting ringsSetting;
  setting: private final DoubleSetting lineWidthSetting;
  setting: private final ColorSetting gradientColor2Setting;
  setting: private final ColorSetting gradientColor1Setting;
  setting: private final ChoiceSetting targetsSetting = new ChoiceSetting("Targets", "Players", "Players", "Living");
  setting: private final ChoiceSetting colorModeSetting = new ChoiceSetting("Color Mode", "Mochi Theme", "Mochi Theme", "Gradient", "Custom");
  setting: private final ColorSetting customColorSetting;
  setting: private final DoubleSetting orbsPerRingSetting;
  setting: this.styleSetting = new ChoiceSetting("Style", "Halo", "Halo", "Rings", "Aura");
  setting: this.ringsSetting = new DoubleSetting("Rings", 1.0, 5.0, 2.0, 1.0);
  setting: this.orbsPerRingSetting = new DoubleSetting("Orbs Per Ring", 5.0, 20.0, 12.0, 1.0);
  setting: this.orbSizeSetting = new DoubleSetting("Orb Size", 0.5, 2.0, 1.0, 0.05);
  setting: this.speedSetting = new DoubleSetting("Speed", 0.5, 5.0, 2.0, 0.1);
  setting: this.heightOffsetSetting = new DoubleSetting("Height Offset", 0.0, 1.0, 0.55, 0.05);
  setting: this.lineWidthSetting = new DoubleSetting("Line Width", 1.0, 4.0, 2.0, 0.25);
  setting: this.cornerBracketsSetting = new BooleanSetting("Corner Brackets", true);
  setting: this.throughWallsSetting = new BooleanSetting("Through Walls", true);
  setting: this.customColorSetting = new ColorSetting("Custom Color", new Color(120, 240, 255, 220));
  setting: this.gradientColor1Setting = new ColorSetting("Gradient Color 1", new Color(255, 60, 120));
  setting: this.gradientColor2Setting = new ColorSetting("Gradient Color 2", new Color(70, 140, 255));
- hooks: onDisable

## docs/porting/mochi/TargetHUDModule.java (19298 bytes, 381 lines)
- class: TargetHUDModule extends Module
- super-name: 'Target HUD' args-tail: , "Displays information about the current combat target", -1, ModuleCategory.RENDER
  setting: private final BooleanSetting blurSetting;
  setting: private final ColorSetting customColorSetting;
  setting: private final BooleanSetting camoSetting;
  setting: private final BooleanSetting particlesSetting;
  setting: private final DoubleSetting particleCountSetting;
  setting: private final ChoiceSetting colorModeSetting = new ChoiceSetting("Color Mode", "Mochi Theme", "Mochi Theme", "Custom");
  setting: private final DoubleSetting scaleSetting;
  setting: private final BooleanSetting animationsSetting;
  setting: private final DoubleSetting cornerRadiusSetting;
  setting: private final DoubleSetting transparencySetting;
  setting: this.customColorSetting = new ColorSetting("Custom Color", new Color(255, 105, 151));
  setting: this.scaleSetting = new DoubleSetting("Scale", 0.8, 1.6, 1.0, 0.05);
  setting: this.cornerRadiusSetting = new DoubleSetting("Corner Radius", 2.0, 16.0, 6.0, 1.0);
  setting: this.transparencySetting = new DoubleSetting("Transparency", 0.0, 255.0, 158.0, 5.0);
  setting: this.animationsSetting = new BooleanSetting("Animations", true);
  setting: this.blurSetting = new BooleanSetting("Blur", true);
  setting: this.camoSetting = new BooleanSetting("Camo", false);
  setting: this.particlesSetting = new BooleanSetting("Particles", true);
  setting: this.particleCountSetting = new DoubleSetting("Particle Count", 5.0, 30.0, 14.0, 1.0);
- hooks: onDisable

## docs/porting/mochi/ThemeManagerModule.java (344 bytes, 15 lines)
- class: ThemeManagerModule extends Module
- super-name: 'Theme Manager' args-tail: , "Opens the theme manager", -1, ModuleCategory.CLIENT
- hooks: onEnable

## docs/porting/mochi/TotemHitModule.java (4491 bytes, 132 lines)
- class: TotemHitModule extends Module
- super-name: 'Totem Hit' args-tail: , "Switches to sword when attacking with totem", ModuleCategory.COMBAT
  setting: private final DoubleSetting switchDelaySetting;
  setting: this.switchDelaySetting = new DoubleSetting("Switch Delay", 10.0, (100.0), (30.0), (1.0));
- hooks: onDisable, onTick

## docs/porting/mochi/TrajectoriesModule.java (20765 bytes, 407 lines)
- class: TrajectoriesModule extends Module
- super-name: 'Trajectories' args-tail: , "Shows projectile trajectory path", -1, ModuleCategory.RENDER
  setting: private final BooleanSetting landingReticleSetting;
  setting: private final BooleanSetting trackThrownSetting;
  setting: private final DoubleSetting dotSpacingSetting;
  setting: private final ColorSetting customColorSetting;
  setting: private final BooleanSetting showLandingPointSetting;
  setting: private final DoubleSetting pointSizeSetting;
  setting: private final DoubleSetting trackDurationSSetting;
  setting: private final BooleanSetting throughWallsSetting;
  setting: private final DoubleSetting maxPointsSetting;
  setting: private final ChoiceSetting pathStyleSetting = new ChoiceSetting("Path Style", "Glow Line", "Glow Line", "Dots", "Fading Line");
  setting: private final DoubleSetting lineWidthSetting;
  setting: this.colorModeSetting = new ChoiceSetting("Color Mode", "Mochi Theme", "Mochi Theme", "Gradient", "Custom");
  setting: this.customColorSetting = new ColorSetting("Custom Color", new Color(255, 255, 255, 210));
  setting: this.showLandingPointSetting = new BooleanSetting("Show Landing Point", true);
  setting: this.landingReticleSetting = new BooleanSetting("Landing Reticle", true);
  setting: this.trackThrownSetting = new BooleanSetting("Track Thrown", true);
  setting: this.trackDurationSSetting = new DoubleSetting("Track Duration (s)", 1.0, 10.0, 3.0, 0.5);
  setting: this.lineWidthSetting = new DoubleSetting("Line Width", 1.0, 5.0, 1.8, 0.2);
  setting: this.pointSizeSetting = new DoubleSetting("Point Size", 2.0, 10.0, 5.0, 0.5);
  setting: this.dotSpacingSetting = new DoubleSetting("Dot Spacing", 1.0, 6.0, 2.0, 1.0);
  setting: this.maxPointsSetting = new DoubleSetting("Max Points", 50.0, 500.0, 200.0, 10.0);
  setting: this.throughWallsSetting = new BooleanSetting("Through Walls", true);
- hooks: onDisable

## docs/porting/mochi/TriggerBotModule.java (45101 bytes, 1302 lines)
- class: TriggerBotModule extends Module
- super-name: 'Trigger Bot' args-tail: , "Automatically attacking opponents you're looking at", ModuleCategory.COMBAT
  setting: private final BooleanSetting playersOnlySetting;
  setting: private final BooleanSetting onlyWhenNotDamagedSetting;
  setting: private final BooleanSetting ignoreShieldsSetting;
  setting: private final BooleanSetting onlyOnClickSetting;
  setting: private final BooleanSetting weaponOnlySetting;
  setting: private final BooleanSetting hitInvisiblePlayersSetting;
  setting: private final BooleanSetting distanceCheckSetting;
  setting: private final BooleanSetting onlyCritsSetting;
  setting: private final BooleanSetting unshieldSetting;
  setting: private final BooleanSetting spearReachSetting;
  setting: private final BooleanSetting critAssistSetting;
  setting: private final BooleanSetting antiSweepSetting;
  setting: public static BooleanSetting getPlayersOnlySetting(TriggerBotModule triggerBotModule) {
  setting: public static BooleanSetting getDistanceCheckSetting(TriggerBotModule triggerBotModule) {
  setting: public static BooleanSetting getSpearReachSetting(TriggerBotModule triggerBotModule) {
  setting: public static BooleanSetting getOnlyOnClickSetting(TriggerBotModule triggerBotModule) {
  setting: this.spearReachSetting = new BooleanSetting("Spear Reach", false);
  setting: this.critTimingSetting = new ChoiceSetting("Crit Timing", "Prioritized", stringArray);
  setting: this.critAssistSetting = new BooleanSetting("Crit Assist", true);
  setting: this.critDistanceSetting = new DecimalSetting("Crit Distance", (2.2), 0.0, (3.0), 1);
  setting: this.onlyCritsSetting = new BooleanSetting("Only Crits", false);
  setting: this.targetModeSetting = new ChoiceSetting("Target Mode", "Anyone", stringArray2);
  setting: this.cooldownSetting = new DoubleRangeSetting("Cooldown", 0.0, 100.0, 90.0, (100.0), (1.0));
  setting: this.initialHitDelaySetting = new DecimalSetting("Initial Hit Delay", (0.0), 0.0, 5.0, 0);
  setting: this.onlyWhenNotDamagedSetting = new BooleanSetting("Only When Not Damaged", true);
  setting: this.weaponOnlySetting = new BooleanSetting("Weapon Only", false);
  setting: this.onlyOnClickSetting = new BooleanSetting("Only On Click", false);
  setting: this.playersOnlySetting = new BooleanSetting("Players Only", true);
  setting: this.hitInvisiblePlayersSetting = new BooleanSetting("Hit Invisible Players", false);
  setting: this.distanceCheckSetting = new BooleanSetting("Distance Check", false);
  setting: this.distanceRangeSetting = new DoubleRangeSetting("Distance Range", (0.0), (3.0), (0.0), 3.0, (0.01));
  setting: this.antiSweepSetting = new BooleanSetting("Anti Sweep", false);
  setting: this.unshieldSetting = new BooleanSetting("Unshield", false);
  setting: this.ignoreShieldsSetting = new BooleanSetting("Ignore Shields", false);
  setting: public static BooleanSetting getHitInvisiblePlayersSetting(TriggerBotModule triggerBotModule) {
  setting: public static BooleanSetting getAntiSweepSetting(TriggerBotModule triggerBotModule) {
  setting: public static BooleanSetting getOnlyWhenNotDamagedSetting(TriggerBotModule triggerBotModule) {
- hooks: onDisable, onEnable

## docs/porting/mochi/WatermarkModule.java (8824 bytes, 177 lines)
- class: WatermarkModule extends Module
- super-name: 'Watermark' args-tail: , "Client mark with name, user and clock", -1, ModuleCategory.RENDER
  setting: private final BooleanSetting clockSetting;
  setting: private final StringSetting labelSetting;
  setting: private final BooleanSetting accentSweepSetting;
  setting: private final DoubleSetting bGAlphaSetting;
  setting: private final ChoiceSetting styleSetting = new ChoiceSetting("Style", "Glass", "Glass", "Strip", "Minimal");
  setting: private final DoubleSetting paddingSetting;
  setting: private final BooleanSetting usernameSetting;
  setting: private final DoubleSetting sizeSetting;
  setting: private final BooleanSetting shadowSetting;
  setting: private final BooleanSetting camoSetting;
  setting: this.labelSetting = new StringSetting("Label", ClientText.CLIENT_NAME.toString());
  setting: this.usernameSetting = new BooleanSetting("Username", true);
  setting: this.clockSetting = new BooleanSetting("Clock", false);
  setting: this.sizeSetting = new DoubleSetting("Size", 8.0, 26.0, 13.0, 0.5);
  setting: this.paddingSetting = new DoubleSetting("Padding", 2.0, 16.0, 9.0, 1.0);
  setting: this.bGAlphaSetting = new DoubleSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);
  setting: this.shadowSetting = new BooleanSetting("Shadow", true);
  setting: this.accentSweepSetting = new BooleanSetting("Accent Sweep", true);
  setting: this.camoSetting = new BooleanSetting("Camo", false);

## docs/porting/mochi/XbowCartModule.java (63676 bytes, 1743 lines)
- class: XbowCartModule extends Module
  setting: private final DoubleSetting doubleSetting;
  setting: private final ChoiceSetting modeSetting = new ChoiceSetting("Mode", "Silent", "Silent", "Legit");
  setting: private final BooleanSetting silentSwapSetting;
  setting: private final BooleanSetting safeFallbackSetting;
  setting: private final BooleanSetting safeModeSetting;
  setting: this.activationKeySetting = new KeybindSetting("Activation Key", -1, false);
  setting: this.doubleSetting = new NormalizedRotationSpeedSetting(this, "Rotation Speed", (1.0), 10.0, (10.0), (1.0));
  setting: this.safeModeSetting = new BooleanSetting("Safe Mode", false);
  setting: this.safeFallbackSetting = new BooleanSetting("Safe Fallback", true);
  setting: this.silentSwapSetting = new BooleanSetting("Silent Swap", false);
  setting: public static BooleanSetting getSafeModeSetting(XbowCartModule xbowCartModule) {
  setting: public static DoubleSetting getDoubleSetting(XbowCartModule xbowCartModule) {
- hooks: onDisable, onEnable

## docs/porting/anubis/ActionSetting.java (645 bytes, 30 lines)
- class: ActionSetting extends Setting

## docs/porting/anubis/AdvancedFinder.java (20369 bytes, 505 lines)
- class: AdvancedFinder extends -

## docs/porting/anubis/AhPurchase.java (5311 bytes, 135 lines)
- class: AhPurchase extends -

## docs/porting/anubis/AhSellBot.java (5495 bytes, 161 lines)
- class: AhSellBot extends -

## docs/porting/anubis/AhSellModule.java (8926 bytes, 199 lines)
- class: AhSellModule extends ClientModule
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final ModeSetting count = this.addSetting("items", new ModeSetting("Items", "1", "1", "2", "3", "4", "5", "6", "7", "8", "9"));
  setting: private final ModeSetting pricing = this.addSetting("pricing", new ModeSetting("Pricing", "Fixed", "Fixed", "Auto (beat cheapest)"));
  setting: private final StringSetting[] items = new StringSetting[9];
  setting: private final StringSetting[] enchants = new StringSetting[9];
  setting: private final StringSetting[] prices = new StringSetting[9];
  setting: private final StringSetting undercut;
  setting: private final NumberSetting priceCheck;
  setting: private final NumberSetting relistGap;
  setting: private final NumberSetting ignoreDrops;
  setting: private final NumberSetting salesCheck;
  setting: private final NumberSetting perListing;
  setting: private final NumberSetting maxListings;
  setting: private final NumberSetting listingDelay;
  setting: this.items[i] = this.addSetting("item-" + slot, new StringSetting("Item " + slot, "").hint("e.g. diamond_block").itemPicker());
  setting: this.enchants[i] = this.addSetting("enchants-" + slot, new StringSetting("Enchantments " + slot, "").enchantsFor(this.items[i]));
  setting: this.prices[i] = this.addSetting("price-" + slot, new StringSetting("Price " + slot + " (each)", "").hint("e.g. 5k (Auto: lowest price)"));
  setting: this.undercut = this.addSetting("undercut", new StringSetting("Undercut By", "100").hint("e.g. 100"));
  setting: this.priceCheck = this.addSetting("price-check", new NumberSetting("Price Check (s)", 120.0F, 10.0F, 600.0F).step(10.0F));
  setting: this.relistGap = this.addSetting("relist-gap", new NumberSetting("Relist Higher At (x undercut)", 3.0F, 1.0F, 20.0F).step(0.5F));
  setting: this.ignoreDrops = this.addSetting("ignore-drops", new NumberSetting("Ignore Drops Over (x undercut)", 20.0F, 1.0F, 100.0F).step(1.0F));
  setting: this.salesCheck = this.addSetting("sales-check", new NumberSetting("Sales Check (s)", 20.0F, 5.0F, 300.0F).step(5.0F));
  setting: this.perListing = this.addSetting("per-listing", new NumberSetting("Items Per Listing", 1.0F, 1.0F, 64.0F).step(1.0F));
  setting: this.maxListings = this.addSetting("max-listings", new NumberSetting("Max Listings", 25.0F, 1.0F, 50.0F).step(1.0F));
  setting: this.listingDelay = this.addSetting("listing-delay", new NumberSetting("Listing Delay (s)", 0.0F, 0.0F, 5.0F).step(0.25F));
- hooks: onDisable, onEnable, onPacket

## docs/porting/anubis/AhSniperModule.java (7835 bytes, 170 lines)
- class: AhSniperModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final StringSetting item = this.addSetting(
  setting: "item", new StringSetting("Item", SnipeTarget.Preset.SHARD_AXE.value).presets(SnipeTarget.Preset.choices())
  setting: private final StringSetting maxPrice = this.addSetting("max-price", new StringSetting("Buy Below (each)", "").hint("e.g. 50m"));
  setting: private final StringSetting enchants = this.addSetting("enchants", new StringSetting("Enchantments", "").hint("e.g. protection 2, unbreaking 3, mending"));
  setting: private final ModeSetting enchantMatch = this.addSetting(
  setting: "enchant-match", new ModeSetting("Enchant Match", "Exactly these", "Exactly these", "At least these")
  setting: private final NumberSetting minHours = this.addSetting("min-hours", new NumberSetting("Min Time Left (h)", 0.0F, 0.0F, 48.0F).step(0.5F));
  setting: private final NumberSetting refresh = this.addSetting("refresh", new NumberSetting("Refresh Every (ms)", 300.0F, 100.0F, 2000.0F).step(50.0F));
  setting: private final NumberSetting settle = this.addSetting("settle", new NumberSetting("Wait After Page Change (ms)", 200.0F, 50.0F, 1000.0F).step(25.0F));
  setting: private final StringSetting budget = this.addSetting("budget", new StringSetting("Max Total Spend", "").hint("e.g. 500m, empty = no limit"));
  setting: private final BooleanSetting requireConfirm = this.addSetting("require-confirm", new BooleanSetting("Only Buy With Confirm", false));
  setting: private final NumberSetting maxBuys = this.addSetting("max-buys", new NumberSetting("Stop After (buys, 0 = never)", 0.0F, 0.0F, 100.0F).step(1.0F));
  setting: private final BooleanSetting autoSell = this.addSetting("auto-sell", new BooleanSetting("Auto Sell", false));
  setting: private final StringSetting sellPrice = this.addSetting("sell-price", new StringSetting("Sell Price (each)", "").hint("e.g. 60m"));
- hooks: onDisable, onEnable, onPacket

## docs/porting/anubis/AimAssistModule.java (8390 bytes, 218 lines)
- class: AimAssistModule extends ClientModule
- super-name: 'aim-assist' args-tail: , "Aim Assist", "Eases your crosshair onto the nearest enemy player while you move the mouse.", ModuleCategory.COMBAT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting range = this.addSetting("range", new NumberSetting("Range", 4.0F, 3.0F, 6.0F).step(0.1F));
  setting: private final NumberSetting fov = this.addSetting("fov", new NumberSetting("FOV", 60.0F, 10.0F, 180.0F).step(5.0F));
  setting: private final NumberSetting speed = this.addSetting("speed", new NumberSetting("Speed", 60.0F, 10.0F, 180.0F).step(5.0F));
  setting: private final BooleanSetting weaponsOnly = this.addSetting("weapons-only", new BooleanSetting("Weapons Only", true));
  setting: private final BooleanSetting vertical = this.addSetting("vertical", new BooleanSetting("Vertical", true));
- hooks: onDisable, onTick

## docs/porting/anubis/AirStuckModule.java (1218 bytes, 41 lines)
- class: AirStuckModule extends ClientModule
- super-name: 'air-stuck' args-tail: , "Air Stuck", "Freezes you in place, even mid-air.", ModuleCategory.MOVEMENT
- hooks: onDisable, onEnable

## docs/porting/anubis/AirTrack.java (16580 bytes, 440 lines)
- class: AirTrack extends -

## docs/porting/anubis/AliasPolicy.java (4352 bytes, 145 lines)
- class: AliasPolicy extends -

## docs/porting/anubis/AmethystBypassModule.java (16799 bytes, 382 lines)
- class: AmethystBypassModule extends ClientModule
- super-name: 'amethyst-bypass' args-tail: , "Amethyst Bypass", "Shows amethyst geodes hidden by anti-xray.", ModuleCategory.BASE_RAID
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting method = this.addSetting("method", new ModeSetting("Method", "Bypass", "Bypass", "Light", "ANBS+ Scan"));
  setting: private final NumberSetting minCells = this.addSetting("min-cells", new NumberSetting("Min Cells", 12.0F, 1.0F, 100.0F).step(1.0F));
  setting: private final BooleanSetting tracer = this.addSetting("tracer", new BooleanSetting("Tracer", false));
- hooks: onDisable, onEnable, onPacketApplied, onRender3D, onTick

## docs/porting/anubis/AnchorAuraModule.java (22055 bytes, 525 lines)
- class: AnchorAuraModule extends ClientModule
- super-name: 'anchor-aura' args-tail: , "Anchor Aura", "Places, charges and detonates respawn anchors on nearby enemies.", ModuleCategory.COMBAT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting minDamage = this.addSetting("min-damage", new NumberSetting("Min Damage", 6.0F, 0.0F, 20.0F).step(0.5F));
  setting: private final NumberSetting maxSelfDamage = this.addSetting("max-self-damage", new NumberSetting("Max Self Damage", 6.0F, 0.0F, 20.0F).step(0.5F));
  setting: private final BooleanSetting render = this.addSetting("render", new BooleanSetting("Render", true));
  setting: private final ColorSetting renderColor = this.addSetting("render-color", new ColorSetting("Render Color", -26052));
  setting: private final NumberSetting turnSpeed = this.addSetting("turn-speed", new NumberSetting("Turn Speed", 4.5F, 1.0F, 10.0F).step(0.5F));
  setting: private final BooleanSetting protectLoot = this.addSetting("protect-loot", new BooleanSetting("Protect Loot", true));
- hooks: onDisable, onPacketReceive, onRender3D, onTick, renderHudOverlay

## docs/porting/anubis/AnchorGuard.java (13078 bytes, 318 lines)
- class: AnchorGuard extends -

## docs/porting/anubis/AntiGhostBlockModule.java (4747 bytes, 137 lines)
- class: AntiGhostBlockModule extends ClientModule
- hooks: onDisable, onEnable, onTick

## docs/porting/anubis/AntiTrapModule.java (4890 bytes, 132 lines)
- class: AntiTrapModule extends ClientModule
- super-name: 'anti-trap' args-tail: , "Anti Trap", "Allows you to escape from armor stands and chest minecarts.", ModuleCategory.DONUT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: private final BooleanSetting removeExisting = this.addSetting("remove-existing", new BooleanSetting("Remove Existing", true));
  setting: private final BooleanSetting preventSpawn = this.addSetting("prevent-spawn", new BooleanSetting("Prevent Spawn", true));
  setting: private final BooleanSetting armorStands = this.addSetting("armor-stands", new BooleanSetting("Armor Stands", true));
  setting: private final BooleanSetting chestMinecarts = this.addSetting("chest-minecarts", new BooleanSetting("Chest Minecarts", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/AntiVanishModule.java (65363 bytes, 1563 lines)
- class: AntiVanishModule extends ClientModule
- super-name: 'anti-vanish' args-tail: , "Anti Vanish", "Detects vanished players.", ModuleCategory.DONUT
- hooks: onDisable, onEnable, onPacketReceiveNetty, onPacketSend, onTick

## docs/porting/anubis/AtmosphereAurora.java (3993 bytes, 98 lines)
- class: AtmosphereAurora extends -

## docs/porting/anubis/AtmosphereModule.java (17712 bytes, 393 lines)
- class: AtmosphereModule extends ClientModule
- super-name: 'atmosphere' args-tail: , "Atmosphere", "A custom sky with stars and an aurora.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting theme = this.addSetting(
  setting: "theme", new ModeSetting("Theme", "Borealis", "Borealis", "Nebula", "Anubis", "Frost", "Crimson", "Custom")
  setting: private final ColorSetting nightColor = this.addSetting("night-color", new ColorSetting("Night Sky Color", -16047568));
  setting: private final ColorSetting sunsetColor = this.addSetting("sunset-color", new ColorSetting("Sunset Color", -3703914));
  setting: private final ColorSetting auroraColor = this.addSetting("aurora-color", new ColorSetting("Aurora Color", -13697126));
  setting: private final ColorSetting auroraTopColor = this.addSetting("aurora-top-color", new ColorSetting("Aurora Top Color", -7713281));
  setting: private final ModeSetting skyShader = this.addSetting(
  setting: "sky-shader", new ModeSetting("Sky Shader", "Off", "Off", "Space", "Northern Lights", "Ringed Planet", "Black Hole")
  setting: private final NumberSetting shaderDaytime = this.addSetting("sky-shader-daytime", new NumberSetting("Daytime Strength", 1.0F, 0.0F, 1.0F).step(0.05F));
  setting: private final NumberSetting shaderBrightness = this.addSetting("sky-shader-brightness", new NumberSetting("Shader Brightness", 1.0F, 0.2F, 2.0F).step(0.1F));
  setting: private final NumberSetting shaderSpeed = this.addSetting("sky-shader-speed", new NumberSetting("Shader Speed", 1.0F, 0.0F, 3.0F).step(0.1F));
  setting: private final NumberSetting shaderStars = this.addSetting("sky-shader-stars", new NumberSetting("Shader Stars", 1.0F, 0.0F, 2.0F).step(0.1F));
  setting: private final NumberSetting shaderEffect = this.addSetting("sky-shader-effect", new NumberSetting("Nebula / Aurora Strength", 1.0F, 0.0F, 2.0F).step(0.1F));
  setting: private final NumberSetting shaderBand = this.addSetting("sky-shader-galaxy", new NumberSetting("Galaxy Band", 1.0F, 0.0F, 2.0F).step(0.1F));
  setting: private final BooleanSetting gradientSky = this.addSetting("gradient-sky", new BooleanSetting("Gradient Sky", true));
  setting: private final BooleanSetting keepInRain = this.addSetting("keep-in-rain", new BooleanSetting("Keep In Rain", true));
  setting: private final BooleanSetting celestialGlow = this.addSetting("sun-moon-glow", new BooleanSetting("Sun & Moon Glow", true));
  setting: private final BooleanSetting stars = this.addSetting("stars", new BooleanSetting("Stars", true));
  setting: private final NumberSetting starBrightness = this.addSetting("star-brightness", new NumberSetting("Star Brightness", 1.3F, 0.5F, 2.0F).step(0.1F));
  setting: private final BooleanSetting milkyWay = this.addSetting("milky-way", new BooleanSetting("Milky Way", true));
  setting: private final NumberSetting milkyWayBrightness = this.addSetting(
  setting: "milky-way-brightness", new NumberSetting("Milky Way Brightness", 1.0F, 0.2F, 2.0F).step(0.1F)
  setting: private final BooleanSetting shootingStars = this.addSetting("shooting-stars", new BooleanSetting("Shooting Stars", true));
  setting: private final ModeSetting aurora = this.addSetting("aurora", new ModeSetting("Aurora", "Always", "Always", "Cold Biomes", "Off"));
  setting: private final NumberSetting auroraBrightness = this.addSetting("aurora-brightness", new NumberSetting("Aurora Brightness", 1.0F, 0.2F, 2.0F).step(0.1F));
  setting: private final NumberSetting auroraSpeed = this.addSetting("aurora-speed", new NumberSetting("Aurora Speed", 1.0F, 0.2F, 3.0F).step(0.1F));
  setting: private final BooleanSetting cloudColors = this.addSetting("cloud-colors", new BooleanSetting("Cloud Colors", true));
  setting: private final BooleanSetting endSky = this.addSetting("end-sky", new BooleanSetting("End Sky", true));
  setting: private final BooleanSetting netherColors = this.addSetting("nether-colors", new BooleanSetting("Nether Colors", true));
- hooks: onDisable

## docs/porting/anubis/AtmosphereShaderSky.java (8389 bytes, 198 lines)
- class: AtmosphereShaderSky extends -

## docs/porting/anubis/AtmosphereSky.java (14040 bytes, 333 lines)
- class: AtmosphereSky extends -

## docs/porting/anubis/AtmosphereStars.java (13042 bytes, 324 lines)
- class: AtmosphereStars extends -

## docs/porting/anubis/AuctionHouse.java (31262 bytes, 892 lines)
- class: AuctionHouse extends -

## docs/porting/anubis/AuraBlur.java (5211 bytes, 127 lines)
- class: AuraBlur extends -

## docs/porting/anubis/AutoCityModule.java (10731 bytes, 263 lines)
- class: AutoCityModule extends ClientModule
- hooks: onDisable, onEnable, onTick

## docs/porting/anubis/AutoClickerModule.java (10615 bytes, 244 lines)
- class: AutoClickerModule extends ClientModule
- super-name: 'auto-clicker' args-tail: , "Auto Clicker", "Clicks the left and/or right mouse button at a randomised, human CPS.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting left = this.addSetting("left", new ModeSetting("Left", "Click", "Click", "Hold", "Off"));
  setting: private final NumberSetting leftMin = this.addSetting("left-min-cps", new NumberSetting("Left Min CPS", 9.0F, 1.0F, 20.0F).step(1.0F));
  setting: private final NumberSetting leftMax = this.addSetting("left-max-cps", new NumberSetting("Left Max CPS", 13.0F, 1.0F, 20.0F).step(1.0F));
  setting: private final ModeSetting right = this.addSetting("right", new ModeSetting("Right", "Off", "Click", "Hold", "Off"));
  setting: private final NumberSetting rightMin = this.addSetting("right-min-cps", new NumberSetting("Right Min CPS", 8.0F, 1.0F, 20.0F).step(1.0F));
  setting: private final NumberSetting rightMax = this.addSetting("right-max-cps", new NumberSetting("Right Max CPS", 12.0F, 1.0F, 20.0F).step(1.0F));
  setting: private final NumberSetting randomization = this.addSetting("randomization", new NumberSetting("Randomization", 15.0F, 0.0F, 40.0F).step(1.0F));
  setting: private final BooleanSetting onlyWhileHeld = this.addSetting("only-while-held", new BooleanSetting("Only While Held", false));
  setting: private final BooleanSetting breakBlocks = this.addSetting("break-blocks", new BooleanSetting("Break Blocks", true));
  setting: private final ModeSetting mode;
  setting: private final NumberSetting minCps;
  setting: private final NumberSetting maxCps;
  setting: Button(boolean isLeft, ModeSetting mode, NumberSetting minCps, NumberSetting maxCps, Function<Minecraft, KeyMapping> mapping) {
- hooks: onDisable, onTick

## docs/porting/anubis/AutoEatModule.java (6137 bytes, 163 lines)
- class: AutoEatModule extends ClientModule
- super-name: 'auto-eat' args-tail: , "Auto Eat", "Eats hotbar or offhand food once hunger or health drops too low.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting hunger = this.addSetting("hunger", new NumberSetting("Hunger", 16.0F, 0.0F, 20.0F).step(1.0F));
  setting: private final NumberSetting health = this.addSetting("health", new NumberSetting("Health", 10.0F, 0.0F, 20.0F).step(1.0F));
- hooks: onDisable, onTick

## docs/porting/anubis/AutoInvTotemModule.java (18768 bytes, 443 lines)
- class: AutoInvTotemModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "Inventory", "Inventory", "Hotbar Swap"));
  setting: private final BooleanSetting hotbarRefill = this.addSetting("hotbar-refill", new BooleanSetting("Hotbar Refill", false));
  setting: private final NumberSetting hotbarSlot = this.addSetting("hotbar-slot", new NumberSetting("Hotbar Slot", 1.0F, 1.0F, 9.0F).step(1.0F));
  setting: private final NumberSetting reactionDelay = this.addSetting("reaction-delay", new NumberSetting("Reaction Delay", 0.0F, 0.0F, 10.0F).step(1.0F));
  setting: private final NumberSetting swapDelay = this.addSetting("swap-delay", new NumberSetting("Swap Delay", 1.0F, 0.0F, 10.0F).step(1.0F));
  setting: private final NumberSetting closeDelay = this.addSetting("close-delay", new NumberSetting("Close Delay", 0.0F, 0.0F, 10.0F).step(1.0F));
  setting: private final NumberSetting switchBackDelay = this.addSetting("switch-back-delay", new NumberSetting("Switch Back Delay", 2.0F, 0.0F, 10.0F).step(1.0F));
  setting: private final BooleanSetting doubleHand = this.addSetting("double-hand", new BooleanSetting("Double Hand", false));
- hooks: onDisable, onEnable, onTick

## docs/porting/anubis/AutoJumpModule.java (2132 bytes, 54 lines)
- class: AutoJumpModule extends ClientModule
- super-name: 'auto-jump' args-tail: , "Auto Jump", "Automatically jumps.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "Jump", "Jump", "LowHop"));
  setting: private final ModeSetting jumpIf = this.addSetting("jump-if", new ModeSetting("Jump If", "Always", "Sprinting", "Walking", "Always"));
  setting: private final NumberSetting velocityHeight = this.addSetting("velocity-height", new NumberSetting("Velocity Height", 0.25F, 0.0F, 2.0F).step(0.05F));
- hooks: onEnable

## docs/porting/anubis/AutoReconnectModule.java (4574 bytes, 102 lines)
- class: AutoReconnectModule extends ClientModule
- super-name: 'auto-reconnect' args-tail: , "Auto Reconnect", "Reconnects to the last server after an unexpected disconnect.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Delay", 5.0F, 3.0F, 60.0F).step(1.0F));

## docs/porting/anubis/AutoRelogModule.java (4957 bytes, 131 lines)
- class: AutoRelogModule extends ClientModule
- super-name: 'auto-relog' args-tail: , "Auto Relog", "Relogs once when you go down to deepslate level.", ModuleCategory.DONUT
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting yLevel = this.addSetting("y-level", new NumberSetting("Y Level", 0.0F, -60.0F, 16.0F).step(1.0F));
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Delay", 3.0F, 1.0F, 30.0F).step(0.5F));
- hooks: onDisable, onEnable

## docs/porting/anubis/AutoSellModule.java (8305 bytes, 217 lines)
- class: AutoSellModule extends ClientModule
  setting: "never-sell", new StringListSetting("Never Sell", "minecraft:netherite_sword", "golden_apple", "minecraft:totem_of_undying").itemPicker()
- hooks: onDisable, onEnable, onTick

## docs/porting/anubis/AutoTotemModule.java (9904 bytes, 258 lines)
- class: AutoTotemModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting refillDelay = this.addSetting("refill-delay", new NumberSetting("Refill Delay", 3.0F, 1.0F, 10.0F).step(1.0F));
  setting: private final BooleanSetting useHotbar = this.addSetting("use-hotbar-totems", new BooleanSetting("Use Hotbar Totems", false));
- hooks: onDisable, onEnable, onPacketApplied, onPacketReceiveNetty, onRender2D, onTick

## docs/porting/anubis/AutoTpaHereModule.java (65193 bytes, 1681 lines)
- class: AutoTpaHereModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final ModeSetting command = this.addSetting("command", new ModeSetting("Command", "tpahere", "tpahere", "tpa"));
  setting: private final ModeSetting order = this.addSetting("order", new ModeSetting("Order", "A to Z", "A to Z", "Z to A", "Random"));
  setting: private final StringSetting letters = this.addSetting("letters", new StringSetting("Letters", "").hint("All letters, or e.g. abc or k-m"));
  setting: private final StringSetting startLetter = this.addSetting("start-letter", new StringSetting("Start Letter", "").hint("First letter in the order"));
  setting: private final BooleanSetting numbers = this.addSetting("numbers", new BooleanSetting("Include 0-9 and _", false));
  setting: private final BooleanSetting bedrock = this.addSetting("bedrock", new BooleanSetting("Bedrock Players Only", false));
  setting: private final BooleanSetting repeat = this.addSetting("repeat", new BooleanSetting("Repeat Forever", true));
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Delay (s)", 1.0F, 0.25F, 30.0F).step(0.25F));
  setting: private final BooleanSetting skipOffline = this.addSetting("skip-offline", new BooleanSetting("Skip Offline Players", true));
  setting: private final BooleanSetting joinersFirst = this.addSetting("joiners-first", new BooleanSetting("New Players First", false));
  setting: private final StringListSetting neverRequest = this.addSetting("never-request", new StringListSetting("Never Request"));
  setting: private final NumberSetting sendMinutes = this.addSetting("send-minutes", new NumberSetting("Send For (min, 0 = always)", 0.0F, 0.0F, 240.0F).step(1.0F));
  setting: private final NumberSetting restMinutes = this.addSetting("rest-minutes", new NumberSetting("Then Rest (min)", 0.0F, 0.0F, 240.0F).step(1.0F));
  setting: private final NumberSetting pauseRadius = this.addSetting("pause-radius", new NumberSetting("Pause Radius", 6.0F, 1.0F, 64.0F).step(0.5F));
  setting: private final NumberSetting resumeAfter = this.addSetting("resume-after", new NumberSetting("Resume After (s)", 2.5F, 0.0F, 60.0F).step(0.5F));
  setting: private final BooleanSetting attack = this.addSetting("attack", new BooleanSetting("Attack", true));
  setting: private final NumberSetting attackRadius = this.addSetting("attack-radius", new NumberSetting("Attack Radius", 1.5F, 0.5F, 6.0F).step(0.1F));
  setting: private final NumberSetting swordSlot = this.addSetting("sword-slot", new NumberSetting("Sword Slot (0 = auto)", 0.0F, 0.0F, 9.0F).step(1.0F));
  setting: private final NumberSetting eatBelow = this.addSetting("eat-below", new NumberSetting("Eat Below (hearts, 0 = never)", 5.0F, 0.0F, 10.0F).step(0.5F));
  setting: private final NumberSetting appleSlot = this.addSetting("apple-slot", new NumberSetting("Apple Slot (0 = auto)", 0.0F, 0.0F, 9.0F).step(1.0F));
  setting: private final NumberSetting eatCooldown = this.addSetting("eat-cooldown", new NumberSetting("Eat Cooldown (s)", 2.5F, 0.5F, 30.0F).step(0.5F));
  setting: private final BooleanSetting enchantedFirst = this.addSetting("enchanted-first", new BooleanSetting("Enchanted Apples First", false));
  setting: private final BooleanSetting autoRespawn = this.addSetting("auto-respawn", new BooleanSetting("Auto Respawn", true));
  setting: private final StringSetting respawnCommand = this.addSetting("respawn-command", new StringSetting("Respawn Command", "").hint("e.g. /home"));
  setting: private final BooleanSetting autoSell = this.addSetting("auto-sell", new BooleanSetting("Auto Sell", true));
  setting: "never-sell", new StringListSetting("Never Sell", "diamond_sword", "golden_apple", "totem_of_undying").itemPicker()
- hooks: onDisable, onEnable, onPacket, onTick

## docs/porting/anubis/AutoTrapModule.java (11674 bytes, 273 lines)
- class: AutoTrapModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting range = this.addSetting("range", new NumberSetting("Range", 4.0F, 1.0F, 6.0F).step(0.5F));
  setting: private final BooleanSetting rotate = this.addSetting("rotate", new BooleanSetting("Rotate", true));
  setting: private final NumberSetting perTick = this.addSetting("blocks-per-tick", new NumberSetting("Blocks Per Tick", 4.0F, 1.0F, 8.0F).step(1.0F));
  setting: private final BooleanSetting top = this.addSetting("top-block", new BooleanSetting("Top Block", true));
  setting: private final BooleanSetting show = this.addSetting("show-target", new BooleanSetting("Show Target", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/AutoWalkModule.java (6998 bytes, 178 lines)
- class: AutoWalkModule extends ClientModule
- super-name: 'auto-walk' args-tail: , "Auto Walk", "Automatically walks forward.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: private final ModeSetting direction = this.addSetting(
  setting: "simple-direction", new ModeSetting("Simple Direction", "Forwards", "Forwards", "Backwards", "Left", "Right")
  setting: private final BooleanSetting disableOnInput = this.addSetting("disable-on-input", new BooleanSetting("Disable On Input", false));
  setting: private final BooleanSetting disableOnY = this.addSetting("disable-on-y-change", new BooleanSetting("Disable On Y Change", false));
  setting: private final BooleanSetting waitForChunks = this.addSetting("no-unloaded-chunks", new BooleanSetting("No Unloaded Chunks", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/BetterSusChunkModule.java (42445 bytes, 1044 lines)
- class: BetterSusChunkModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting simDistance = this.addSetting("sim-distance", new NumberSetting("Simulation Distance", 4.0F, 2.0F, 16.0F).step(1.0F));
  setting: private final ColorSetting chunkColor = this.addSetting("chunk-color", new ColorSetting("Chunk Color", -65536));
  setting: private final NumberSetting sensitivity = this.addSetting("min-flag", new NumberSetting("Sensitivity", 40.0F, 1.0F, 500.0F).step(1.0F));
  setting: private final BooleanSetting holeFilter = this.addSetting("hole-filter", new BooleanSetting("Hole Filter", false));
  setting: private final NumberSetting holeDistance = this.addSetting("hole-distance", new NumberSetting("Hole Distance", 2.0F, 0.0F, 8.0F).step(1.0F));
  setting: private final BooleanSetting customEvidence = this.addSetting("custom-evidence", new BooleanSetting("Custom Flags", false));
  setting: private final BooleanSetting[] evidence = new BooleanSetting[]{
  setting: for (BooleanSetting kind : this.evidence) {
  setting: private BooleanSetting evidence(String id, String name) {
  setting: return this.addSetting(id, new BooleanSetting(name, true));
- hooks: onBlockUpdate, onDisable, onEnable, onPacketApplied, onRender3D, onTick

## docs/porting/anubis/BlockColorListSetting.java (27945 bytes, 754 lines)
- class: BlockColorListSetting extends Setting
  setting: return ColorSetting.hex(rgbaToArgb(rgba));
  setting: return new BlockColorListSetting("Block Colors", () -> buildEntries(id -> false), white());
  setting: return new BlockColorListSetting(name, () -> buildEntries(enabled::contains), white(), true, List.copyOf(defaults));
  setting: return new BlockColorListSetting("Block Colors", BlockColorListSetting::buildBlockEntityDebugEntries, white());

## docs/porting/anubis/BlockEntityDebugModule.java (13925 bytes, 335 lines)
- class: BlockEntityDebugModule extends ClientModule
- super-name: 'block-entity-debug' args-tail: , "Block Entity Debug", "Renders every leaked block entity as ESP (always-on Netty capture
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: private final ModeSetting sDetection = this.addSetting("detection", new ModeSetting("Detection", "All", "All", "Below Zero", "Below -20", "Below -30"));
  setting: private final BooleanSetting sBlockFilter = this.addSetting("block-filter", new BooleanSetting("Block Filter", false));
  setting: private final BooleanSetting sChat = this.addSetting("chat", new BooleanSetting("Chat Notifications", false));
  setting: private final BooleanSetting sShowNbt = this.addSetting("show-nbt", new BooleanSetting("Show NBT", true));
  setting: private final BooleanSetting sHints = this.addSetting("hidden-hints", new BooleanSetting("Hidden Block Hints", true));
  setting: private final BooleanSetting sLightLeaks = this.addSetting("light-leaks", new BooleanSetting("Light Leaks", true));
  setting: private final BooleanSetting sTracers = this.addSetting("tracers", new BooleanSetting("Tracers", true));
  setting: private final BooleanSetting sCustomTracerColor = this.addSetting("custom-tracer-color", new BooleanSetting("Custom Tracer Color", false));
  setting: private final ColorSetting sTracerColor = this.addSetting("tracer-color", new ColorSetting("Tracer Color", -1));
- hooks: onDisable, onEnable, onPacketApplied, onPacketReceiveNetty, onRender3D, onTick

## docs/porting/anubis/BlockEspModule.java (3464 bytes, 103 lines)
- class: BlockEspModule extends ClientModule
- super-name: 'block-esp' args-tail: , "Block ESP", "Highlights chosen blocks; touching blocks merge into one shape.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: private final BooleanSetting sTracers = this.addSetting("tracers", new BooleanSetting("Tracers", false));
- hooks: onDisable, onEnable, onRender3D

## docs/porting/anubis/BlockNotifierModule.java (5453 bytes, 158 lines)
- class: BlockNotifierModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: private final BooleanSetting sound = this.addSetting("sound", new BooleanSetting("Sound", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/BlockOverlayModule.java (21830 bytes, 502 lines)
- class: BlockOverlayModule extends ClientModule
- super-name: 'block-overlay' args-tail: , "Block Overlay", "A smooth, animated outline and fill on the block you look at.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting style = this.addSetting("style", new ModeSetting("Style", "Both", "Both", "Outline", "Fill"));
  setting: private final ModeSetting colorMode = this.addSetting("color-mode", new ModeSetting("Color Mode", "Theme", "Theme", "Gradient", "Solid", "Rainbow"));
  setting: private final ColorSetting color = this.addSetting("color", new ColorSetting("Color", -871878));
  setting: private final ColorSetting secondColor = this.addSetting("second-color", new ColorSetting("Second Color", -6480));
  setting: private final BooleanSetting flow = this.addSetting("flow", new BooleanSetting("Flow", true));
  setting: private final NumberSetting fillOpacity = this.addSetting("fill-opacity", new NumberSetting("Fill Opacity", 20.0F, 2.0F, 60.0F).step(1.0F));
  setting: private final NumberSetting width = this.addSetting("width", new NumberSetting("Width", 2.0F, 1.0F, 5.0F).step(0.5F));
  setting: private final BooleanSetting glow = this.addSetting("glow", new BooleanSetting("Glow", true));
  setting: private final BooleanSetting smooth = this.addSetting("smooth", new BooleanSetting("Smooth", true));
  setting: private final NumberSetting smoothSpeed = this.addSetting("smooth-speed", new NumberSetting("Smooth Speed", 16.0F, 4.0F, 40.0F).step(1.0F));
  setting: private final BooleanSetting miningProgress = this.addSetting("mining-progress", new BooleanSetting("Mining Progress", true));
  setting: private final BooleanSetting faceOnly = this.addSetting("face-only", new BooleanSetting("Face Only", false));
  setting: private final BooleanSetting seeThrough = this.addSetting("see-through", new BooleanSetting("See Through", false));
- hooks: onDisable, onRender3D

## docs/porting/anubis/BoatFlyModule.java (4378 bytes, 106 lines)
- class: BoatFlyModule extends ClientModule
- super-name: 'boat-fly' args-tail: , "Boat Fly", "Transforms your boat (or any ridden vehicle
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting speed = this.addSetting("speed", new NumberSetting("Speed", 10.0F, 0.0F, 50.0F).step(0.5F));
  setting: private final NumberSetting verticalSpeed = this.addSetting("vertical-speed", new NumberSetting("Vertical Speed", 6.0F, 0.0F, 20.0F).step(0.5F));
  setting: private final NumberSetting fallSpeed = this.addSetting("fall-speed", new NumberSetting("Fall Speed", 0.0F, 0.0F, 10.0F).step(0.1F));
  setting: private final BooleanSetting antiKick = this.addSetting("anti-fly-kick", new BooleanSetting("Anti Fly Kick", true));
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Delay", 40.0F, 1.0F, 80.0F).step(1.0F));
  setting: private final BooleanSetting cancelServerPackets = this.addSetting("cancel-server-packets", new BooleanSetting("Cancel Server Packets", false));
- hooks: onDisable, onEnable, onVehicleSetback

## docs/porting/anubis/BoatNoclipModule.java (15562 bytes, 402 lines)
- class: BoatNoclipModule extends ClientModule
- super-name: 'boat-noclip' args-tail: , "Boat Noclip", "Fly your boat through blocks and entities.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting speed = this.addSetting("speed", new NumberSetting("Speed", 10.0F, 0.0F, 320.0F).step(0.5F));
  setting: private final NumberSetting speedInsideBlocks = this.addSetting(
  setting: "speed-inside-blocks", new NumberSetting("Speed Inside Blocks", 5.0F, 0.0F, 320.0F).step(0.5F)
  setting: private final NumberSetting verticalSpeed = this.addSetting("vertical-speed", new NumberSetting("Vertical Speed", 6.0F, 0.0F, 320.0F).step(0.5F));
  setting: private final NumberSetting fallSpeed = this.addSetting("fall-speed", new NumberSetting("Fall Speed", 0.0F, 0.0F, 10.0F).step(0.1F));
  setting: private final BooleanSetting lavaProtection = this.addSetting("lava-protection", new BooleanSetting("Lava Protection", true));
  setting: private final BooleanSetting antiKick = this.addSetting("anti-fly-kick", new BooleanSetting("Anti Fly Kick", true));
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Delay", 40.0F, 1.0F, 80.0F).step(1.0F));
- hooks: onDisable, onEnable, onVehicleSetback

## docs/porting/anubis/BooleanSetting.java (1164 bytes, 48 lines)
- class: BooleanSetting extends Setting
  setting: public final class BooleanSetting extends Setting {
  setting: public BooleanSetting(String name, boolean value) {

## docs/porting/anubis/BotBody.java (10142 bytes, 295 lines)
- class: BotBody extends -

## docs/porting/anubis/BotKit.java (5536 bytes, 148 lines)
- class: BotKit extends -

## docs/porting/anubis/BotPause.java (4855 bytes, 152 lines)
- class: BotPause extends -

## docs/porting/anubis/BounceMode.java (5618 bytes, 159 lines)
- class: BounceMode extends ElytraFlightMode
- hooks: onActivate, onDeactivate, onPacketSend, onPositionPacket, onPreTick, onTick

## docs/porting/anubis/BuiltinModuleProvider.java (14670 bytes, 303 lines)
- class: BuiltinModuleProvider extends -

## docs/porting/anubis/Canvas.java (3209 bytes, 102 lines)
- class: Canvas extends -

## docs/porting/anubis/ChatMacroModule.java (6125 bytes, 154 lines)
- class: ChatMacroModule extends ClientModule
- super-name: 'chat-macro' args-tail: , "Chat Macro", "Sends chat messages or commands with a key press.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.KeySetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final ModeSetting slots = this.addSetting("slots", new ModeSetting("Slots", "3", slotChoices()));
  setting: private final ModeSetting pressAction = this.addSetting("on-press", new ModeSetting("On Press", "Send", "Send", "Open in Chat"));
  setting: private final NumberSetting cooldown = this.addSetting("cooldown", new NumberSetting("Cooldown (s)", 1.0F, 1.0F, 10.0F).step(0.5F));
  setting: private final KeySetting[] keys = new KeySetting[8];
  setting: private final StringSetting[] texts = new StringSetting[8];
  setting: this.keys[i] = this.addSetting("macro-" + slot + "-key", new KeySetting("Macro " + slot + " Key", -1));
  setting: this.texts[i] = this.addSetting("macro-" + slot + "-text", new StringSetting("Macro " + slot + " Text", ""));
- hooks: onDisable, onEnable

## docs/porting/anubis/ChunkScannerModule.java (32398 bytes, 837 lines)
- class: ChunkScannerModule extends ClientModule
- super-name: 'chunk-scanner' args-tail: , "Chunk Scanner", "Marks suspicious chunks with signs of player activity.", ModuleCategory.BASE_RAID
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final BooleanSetting advancedScanner = this.addSetting("advanced-scanner", new BooleanSetting("Advanced Scanner", false));
  setting: private final StringSetting seed = this.addSetting("seed", new StringSetting("Seed", ""));
  setting: private final NumberSetting stackHeight = this.addSetting("stack-height", new NumberSetting("Sensitivity", 2.0F, 2.0F, 5.0F).step(1.0F));
  setting: private final NumberSetting spreadRadius = this.addSetting("spread-radius", new NumberSetting("Spread Radius", 1.0F, 0.0F, 16.0F).step(1.0F));
  setting: private final ColorSetting chunkColor = this.addSetting("chunk-color", new ColorSetting("Chunk Color", 1627389951));
  setting: private final BooleanSetting tracers = this.addSetting("tracers", new BooleanSetting("Tracers", true));
  setting: private final BooleanSetting sound = this.addSetting("sound", new BooleanSetting("Sound", true));
  setting: BooleanSetting notifications = this.usesNotifications();
- hooks: onBlockUpdate, onDisable, onEnable, onPacketApplied, onRender3D, onTick

## docs/porting/anubis/ClickTpModule.java (6876 bytes, 138 lines)
- class: ClickTpModule extends ClientModule
- super-name: 'click-tp' args-tail: , "Click TP", "Teleports you to the block you click on.", ModuleCategory.MOVEMENT
- hooks: onEnable

## docs/porting/anubis/ClientModule.java (9492 bytes, 304 lines)
- class: ClientModule extends -
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: private final BooleanSetting showInHud;
  setting: private final BooleanSetting toggleMessage;
  setting: private BooleanSetting notifications;
  setting: this.showInHud = category != ModuleCategory.CLIENT ? this.addSetting("show-in-hud", new BooleanSetting("Show in HUD", true)) : null;
  setting: this.toggleMessage = category != ModuleCategory.CLIENT ? this.addSetting("toggle-message", new BooleanSetting("Toggle Message", true)) : null;
  setting: protected final BooleanSetting usesNotifications() {
  setting: this.notifications = this.insertSetting(standard, "notifications", new BooleanSetting("Notifications", true));
  setting: public final BooleanSetting showInHud() {
- hooks: onClick, onDisable, onEnable

## docs/porting/anubis/ColorGradingModule.java (2304 bytes, 59 lines)
- class: ColorGradingModule extends ClientModule
- super-name: 'color-grading' args-tail: , "Color Grading", "Adds color, contrast and a vignette to the world.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting vibrance = this.addSetting("vibrance", new NumberSetting("Vibrance", 35.0F, 0.0F, 100.0F).step(1.0F));
  setting: private final NumberSetting contrast = this.addSetting("contrast", new NumberSetting("Contrast", 8.0F, -20.0F, 40.0F).step(1.0F));
  setting: private final NumberSetting brightness = this.addSetting("brightness", new NumberSetting("Brightness", 3.0F, -20.0F, 30.0F).step(1.0F));
  setting: private final NumberSetting warmth = this.addSetting("warmth", new NumberSetting("Warmth", 15.0F, -100.0F, 100.0F).step(1.0F));
  setting: private final NumberSetting vignette = this.addSetting("vignette", new NumberSetting("Vignette", 30.0F, 0.0F, 100.0F).step(1.0F));
- hooks: onDisable, onEnable

## docs/porting/anubis/ColorGradingPass.java (5278 bytes, 130 lines)
- class: ColorGradingPass extends -

## docs/porting/anubis/ColorSetting.java (6105 bytes, 183 lines)
- class: ColorSetting extends Setting
  setting: public final class ColorSetting extends Setting {
  setting: public ColorSetting(String name, int argb) {

## docs/porting/anubis/CombatMacroLock.java (974 bytes, 44 lines)
- class: CombatMacroLock extends -

## docs/porting/anubis/Combo.java (9507 bytes, 259 lines)
- class: Combo extends -

## docs/porting/anubis/CompletionRequests.java (1074 bytes, 45 lines)
- class: CompletionRequests extends -

## docs/porting/anubis/CoordSnapperModule.java (12082 bytes, 272 lines)
- class: CoordSnapperModule extends ClientModule
- super-name: 'coord-snapper' args-tail: , "Coord Snapper", "Copies the coordinates you look at or stand on with one key.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.KeySetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final KeySetting key = this.addSetting("key", new KeySetting("Key", -1));
  setting: private final ModeSetting target = this.addSetting("target", new ModeSetting("Target", "Looked At", "Looked At", "Own Position"));
  setting: private final NumberSetting range = this.addSetting("range", new NumberSetting("Range", 256.0F, 16.0F, 512.0F).step(1.0F));
  setting: private final BooleanSetting stopAtFluids = this.addSetting("stop-at-fluids", new BooleanSetting("Stop at Fluids", false));
  setting: private final ModeSetting format = this.addSetting("format", new ModeSetting("Format", "X Y Z", "X Y Z", "X, Y, Z", "/tp Command"));
  setting: private final BooleanSetting includeDimension = this.addSetting("include-dimension", new BooleanSetting("Include Dimension", true));
  setting: private final BooleanSetting confirm = this.addSetting("confirm", new BooleanSetting("Chat Confirmation", true));
  setting: private final BooleanSetting webhook = this.addSetting("webhook", new BooleanSetting("Webhook", false));
  setting: private final StringSetting webhookUrl = this.addSetting("webhook-url", new StringSetting("Webhook URL", ""));
  setting: BooleanSetting notifications = this.usesNotifications();
- hooks: onEnable

## docs/porting/anubis/CosmeticAccent.java (652 bytes, 21 lines)
- class: CosmeticAccent extends -

## docs/porting/anubis/CrystalAuraModule.java (52256 bytes, 1152 lines)
- class: CrystalAuraModule extends ClientModule
- super-name: 'crystal-aura' args-tail: , "Crystal Aura", "Places and breaks end crystals for the most damage.", ModuleCategory.COMBAT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.KeySetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting requireHold = this.addSetting("require-hold", new BooleanSetting("Require Hold", false));
  setting: private final KeySetting holdKey = this.addSetting("hold-key", new KeySetting("Hold Key", 1003));
  setting: private final NumberSetting placeDelay = this.addSetting("place-delay", new NumberSetting("Place Delay", 0.0F, 0.0F, 10.0F).step(1.0F));
  setting: private final NumberSetting breakDelay = this.addSetting("break-delay", new NumberSetting("Break Delay", 0.0F, 0.0F, 10.0F).step(1.0F));
  setting: private final NumberSetting minDamage = this.addSetting("min-damage", new NumberSetting("Min Damage", 4.0F, 0.0F, 20.0F).step(0.5F));
  setting: private final NumberSetting maxSelfDamage = this.addSetting("max-self-damage", new NumberSetting("Max Self Damage", 8.0F, 0.0F, 20.0F).step(0.5F));
  setting: private final BooleanSetting facePlace = this.addSetting("face-place", new BooleanSetting("Face Place", true));
  setting: private final KeySetting forceFacePlace = this.addSetting("force-face-place", new KeySetting("Force Face Place", -1));
  setting: private final BooleanSetting autoObsidian = this.addSetting("auto-obsidian", new BooleanSetting("Auto Obsidian", true));
  setting: private final BooleanSetting switchBack = this.addSetting("switch-back", new BooleanSetting("Switch Back", true));
  setting: private final NumberSetting turnSpeed = this.addSetting("turn-speed", new NumberSetting("Turn Speed", 4.5F, 1.0F, 10.0F).step(0.5F));
  setting: private final NumberSetting viewAngle = this.addSetting("view-angle", new NumberSetting("View Angle", 90.0F, 30.0F, 180.0F).step(5.0F));
  setting: private final BooleanSetting humanize = this.addSetting("humanize", new BooleanSetting("Human Pace", true));
  setting: private final BooleanSetting protectLoot = this.addSetting("protect-loot", new BooleanSetting("Protect Loot", true));
  setting: private final BooleanSetting render = this.addSetting("render", new BooleanSetting("Render", true));
  setting: private final ColorSetting renderColor = this.addSetting("render-color", new ColorSetting("Render Color", -2728705));
- hooks: onAttack, onDisable, onEnable, onPacketReceive, onRender3D, onTick, renderHudOverlay

## docs/porting/anubis/CrystalBotModule.java (105835 bytes, 2497 lines)
- class: CrystalBotModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting range = this.addSetting("range", new NumberSetting("Fight Range", 16.0F, 8.0F, 32.0F).step(1.0F));
  setting: private final BooleanSetting anchors = this.addSetting("anchors", new BooleanSetting("Use Anchors", true));
  setting: private final BooleanSetting launches = this.addSetting("knock-up", new BooleanSetting("Knock-Up Hits", true));
  setting: private final BooleanSetting breach = this.addSetting("break-holes", new BooleanSetting("Break Holes", true));
  setting: private final BooleanSetting guardAnchors = this.addSetting("guard-anchors", new BooleanSetting("Guard Anchors", true));
  setting: private final BooleanSetting surround = this.addSetting("surround", new BooleanSetting("Surround Self", true));
  setting: private final NumberSetting eatBelow = this.addSetting("eat-below", new NumberSetting("Gapple Below HP", 14.0F, 0.0F, 20.0F).step(1.0F));
  setting: private final BooleanSetting mendArmor = this.addSetting("mend-armor", new BooleanSetting("Mend Armor", true));
  setting: private final BooleanSetting escape = this.addSetting("escape-pearls", new BooleanSetting("Escape Pearl", true));
  setting: private final BooleanSetting chase = this.addSetting("chase-pearls", new BooleanSetting("Chase Pearls", true));
  setting: private final BooleanSetting refill = this.addSetting("refill", new BooleanSetting("Refill Hotbar", true));
  setting: private final BooleanSetting learn = this.addSetting("learn", new BooleanSetting("Learn Rivals", true));
  setting: private final BooleanSetting dance = this.addSetting("strafe", new BooleanSetting("Strafe", true));
- hooks: onDisable, onEnable, onPacketApplied, onPacketReceive

## docs/porting/anubis/CrystalDamage.java (12738 bytes, 293 lines)
- class: CrystalDamage extends -

## docs/porting/anubis/CrystalMacroModule.java (17412 bytes, 430 lines)
- class: CrystalMacroModule extends ClientModule
- super-name: 'crystal-macro' args-tail: , "Crystal Macro", "Breaks and places crystals while you hold right-click.", ModuleCategory.COMBAT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting breakDelay = this.addSetting("break-delay", new NumberSetting("Break Delay", 0.0F, 0.0F, 10.0F).step(1.0F));
  setting: private final NumberSetting placeDelay = this.addSetting("place-delay", new NumberSetting("Place Delay", 0.0F, 0.0F, 10.0F).step(1.0F));
  setting: private final BooleanSetting autoObsidian = this.addSetting("auto-obsidian", new BooleanSetting("Auto Obsidian", true));
  setting: private final NumberSetting obsidianDelay = this.addSetting("obsidian-delay", new NumberSetting("Obsidian Delay", 2.0F, 0.0F, 10.0F).step(1.0F));
  setting: private final BooleanSetting switchBack = this.addSetting("switch-back", new BooleanSetting("Switch Back", true));
  setting: private final NumberSetting maxSelfDamage = this.addSetting("max-self-damage", new NumberSetting("Max Self Damage", 8.0F, 0.0F, 20.0F).step(0.5F));
  setting: private final BooleanSetting humanize = this.addSetting("humanize", new BooleanSetting("Human Pace", true));
  setting: private boolean useOnCrosshair(Minecraft mc, LocalPlayer player, NumberSetting delay, CrystalMacroModule.Plan plan) {
  setting: private boolean due(NumberSetting delay) {
- hooks: onAttack, onDisable, onEnable, onTick

## docs/porting/anubis/CrystalOptimizerModule.java (10949 bytes, 290 lines)
- class: CrystalOptimizerModule extends ClientModule
- super-name: 'crystal-optimizer' args-tail: , "Crystal Optimizer", "Removes crystals client-side as soon as your hit breaks them.", ModuleCategory.COMBAT
- hooks: onAttack, onDisable, onEnable, onInteraction, onPacketReceive, onPacketSend, onTick

## docs/porting/anubis/Crystals.java (17646 bytes, 453 lines)
- class: Crystals extends -

## docs/porting/anubis/CustomCrosshairModule.java (14604 bytes, 300 lines)
- class: CustomCrosshairModule extends ClientModule
- super-name: 'custom-crosshair' args-tail: , "Custom Crosshair", "Draws a configurable crosshair in place of the vanilla one.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting style = this.addSetting("style", new ModeSetting("Style", "Cross", "Cross", "T", "X", "Dot", "Circle"));
  setting: private final NumberSetting size = this.addSetting("size", new NumberSetting("Size", 6.0F, 1.0F, 20.0F).step(1.0F));
  setting: private final NumberSetting gap = this.addSetting("gap", new NumberSetting("Gap", 2.0F, 0.0F, 16.0F).step(1.0F));
  setting: private final NumberSetting thickness = this.addSetting("thickness", new NumberSetting("Thickness", 2.0F, 1.0F, 5.0F).step(1.0F));
  setting: private final BooleanSetting centerDot = this.addSetting("center-dot", new BooleanSetting("Center Dot", false));
  setting: private final BooleanSetting outline = this.addSetting("outline", new BooleanSetting("Outline", true));
  setting: private final ModeSetting colorMode = this.addSetting("color-mode", new ModeSetting("Color", "Custom", "Custom", "Accent"));
  setting: private final ColorSetting color = this.addSetting("color", new ColorSetting("Custom Color", -657929));
  setting: private final BooleanSetting targetTint = this.addSetting("target-tint", new BooleanSetting("Target Tint", false));
  setting: private final ColorSetting targetColor = this.addSetting("target-color", new ColorSetting("Target Color", -47814));
  setting: private final BooleanSetting dynamicGap = this.addSetting("dynamic-gap", new BooleanSetting("Dynamic Gap", false));
  setting: private final NumberSetting spread = this.addSetting("spread", new NumberSetting("Spread", 4.0F, 1.0F, 12.0F).step(1.0F));
- hooks: onDisable, onEnable, renderHudOverlay

## docs/porting/anubis/CustomFovModule.java (2221 bytes, 71 lines)
- class: CustomFovModule extends ClientModule
- super-name: 'custom-fov' args-tail: , "Custom Fov", "Changes your field of view (FOV
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting fov = this.addSetting("fov", new NumberSetting("FOV", 110.0F, 30.0F, 160.0F).step(1.0F));
- hooks: onDisable, onEnable

## docs/porting/anubis/CustomGlintModule.java (9742 bytes, 245 lines)
- class: CustomGlintModule extends ClientModule
- super-name: 'custom-glint' args-tail: , "Custom Glint", "Recolours the enchantment glint and changes its speed and pattern size.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting colorMode = this.addSetting("color-mode", new ModeSetting("Color", "Custom", "Custom", "Accent"));
  setting: private final ColorSetting itemColor = this.addSetting("item-color", new ColorSetting("Item Color", -9524994));
  setting: private final BooleanSetting separateArmor = this.addSetting("separate-armor", new BooleanSetting("Separate Armor", false));
  setting: private final ColorSetting armorColor = this.addSetting("armor-color", new ColorSetting("Armor Color", -3697942));
  setting: private final NumberSetting intensity = this.addSetting("intensity", new NumberSetting("Intensity", 1.0F, 0.05F, 1.0F).step(0.05F));
  setting: private final NumberSetting speed = this.addSetting("speed", new NumberSetting("Speed", 1.0F, 0.1F, 4.0F).step(0.1F));
  setting: private final NumberSetting patternSize = this.addSetting("pattern-size", new NumberSetting("Pattern Size", 1.0F, 0.25F, 4.0F).step(0.25F));
- hooks: onDisable, onEnable

## docs/porting/anubis/Dialogs.java (8239 bytes, 236 lines)
- class: Dialogs extends -

## docs/porting/anubis/DigitFont.java (2553 bytes, 78 lines)
- class: DigitFont extends -

## docs/porting/anubis/DiscordPresenceModule.java (10343 bytes, 286 lines)
- class: DiscordPresenceModule extends ClientModule
- super-name: 'discord-presence' args-tail: , "Discord Presence", "Shows Anubis Client and the server you are on in your Discord status.", ModuleCategory.CLIENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: private final BooleanSetting showServerIp = this.addSetting("show-server-ip", new BooleanSetting("Show Server IP", true));
  setting: private final BooleanSetting discordButton = this.addSetting("discord-button", new BooleanSetting("Discord Button", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/DonutNoFallModule.java (2980 bytes, 85 lines)
- class: DonutNoFallModule extends ClientModule
- super-name: 'donut-nofall' args-tail: , "Donut NoFall", "Take no fall damage on DonutSMP.", ModuleCategory.MOVEMENT
- hooks: onEnable, onPacketSend, onTick

## docs/porting/anubis/DonutSell.java (3533 bytes, 95 lines)
- class: DonutSell extends -
  setting: owner, new StringListSetting("Never Sell"), (index, stack) -> wanted.get(index) == null || !stack.is(wanted.get(index)), () -> this.sent = true
- hooks: tick

## docs/porting/anubis/DoubleHand.java (4223 bytes, 131 lines)
- class: DoubleHand extends -
- hooks: tick

## docs/porting/anubis/EasyPlaceModule.java (7383 bytes, 139 lines)
- class: EasyPlaceModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting allBlocks = this.addSetting("all-blocks", new BooleanSetting("All Blocks", true));
  setting: private final BooleanSetting rotationSpoof = this.addSetting("rotation-spoof", new BooleanSetting("Rotation Spoof", true));
  setting: private final NumberSetting maxYawChange = this.addSetting("max-yaw-change", new NumberSetting("Max Yaw Change", 120.0F, 30.0F, 180.0F).step(1.0F));
  setting: private final ModeSetting inventorySource = this.addSetting(
  setting: "inventory-source", new ModeSetting("Inventory Source", InventoryPickSourceMode.HOTBAR_ONLY.title(), InventoryPickSourceMode.titles())
  setting: private final BooleanSetting schematicOnly = this.addSetting("schematic-only", new BooleanSetting("Schematic Only", true));
  setting: private final NumberSetting tickDelay = this.addSetting("tick-delay", new NumberSetting("Tick Delay", 0.0F, 0.0F, 10.0F).step(1.0F));
  setting: private final BooleanSetting fovFilter = this.addSetting("fov-filter", new BooleanSetting("FOV Filter", false));
  setting: private final BooleanSetting drawFov = this.addSetting("draw-fov", new BooleanSetting("Draw FOV", false));
  setting: private final NumberSetting fovDegrees = this.addSetting("fov-degrees", new NumberSetting("FOV Degrees", 60.0F, 10.0F, 180.0F).step(1.0F));
  setting: private final BooleanSetting schematicAura = this.addSetting("schematic-aura", new BooleanSetting("Schematic Aura", true));
  setting: private final NumberSetting auraRange = this.addSetting("aura-range", new NumberSetting("Aura Range", 4.0F, 1.0F, 8.0F).step(0.1F));
  setting: private final BooleanSetting hopperForceFacing = this.addSetting("hopper-force-facing", new BooleanSetting("Hopper Force Facing", true));
  setting: private final BooleanSetting baritoneWalk = this.addSetting("baritone-walk", new BooleanSetting("Baritone Walk", false));
  setting: private final BooleanSetting chatFeedback = this.addSetting("chat-feedback", new BooleanSetting("Chat Feedback", true));
  setting: private final BooleanSetting debug = this.addSetting("debug", new BooleanSetting("Debug Log", false));
- hooks: onDisable, onEnable

## docs/porting/anubis/ElytraFlightMode.java (8123 bytes, 220 lines)
- class: ElytraFlightMode extends -
- hooks: onActivate, onDeactivate, onPacketSend, onPlayerMove, onPositionPacket, onPreTick, onTick

## docs/porting/anubis/ElytraFlightModes.java (243 bytes, 13 lines)

## docs/porting/anubis/ElytraFlyInventory.java (6995 bytes, 200 lines)
- class: ElytraFlyInventory extends -

## docs/porting/anubis/ElytraFlyModule.java (23641 bytes, 452 lines)
- class: ElytraFlyModule extends ClientModule
- super-name: 'elytra-fly' args-tail: , "Elytra Fly", "Gives you more control over your elytra.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: public final ModeSetting flightMode = this.addSetting("mode", new ModeSetting("Mode", "Vanilla", "Vanilla", "Packet", "Pitch40", "Bounce"));
  setting: public final BooleanSetting autoTakeOff = this.addSetting("auto-take-off", new BooleanSetting("Auto Take Off", false));
  setting: public final NumberSetting fallMultiplier = this.addSetting("fall-multiplier", new NumberSetting("Fall Multiplier", 0.01F, 0.0F, 2.0F).step(0.01F));
  setting: public final NumberSetting horizontalSpeed = this.addSetting("horizontal-speed", new NumberSetting("Horizontal Speed", 1.0F, 0.0F, 10.0F).step(0.1F));
  setting: public final NumberSetting verticalSpeed = this.addSetting("vertical-speed", new NumberSetting("Vertical Speed", 1.0F, 0.0F, 10.0F).step(0.1F));
  setting: public final BooleanSetting acceleration = this.addSetting("acceleration", new BooleanSetting("Acceleration", false));
  setting: public final NumberSetting accelerationStep = this.addSetting("acceleration-step", new NumberSetting("Acceleration Step", 1.0F, 0.1F, 5.0F).step(0.1F));
  setting: public final NumberSetting accelerationMin = this.addSetting("acceleration-start", new NumberSetting("Acceleration Start", 0.0F, 0.0F, 10.0F).step(0.1F));
  setting: public final BooleanSetting stopInWater = this.addSetting("stop-in-water", new BooleanSetting("Stop In Water", true));
  setting: public final BooleanSetting dontGoIntoUnloadedChunks = this.addSetting("no-unloaded-chunks", new BooleanSetting("No Unloaded Chunks", true));
  setting: public final BooleanSetting autoHover = this.addSetting("auto-hover", new BooleanSetting("Auto Hover", false));
  setting: public final BooleanSetting noCrash = this.addSetting("no-crash", new BooleanSetting("No Crash", false));
  setting: public final NumberSetting crashLookAhead = this.addSetting("crash-look-ahead", new NumberSetting("Crash Look Ahead", 5.0F, 1.0F, 15.0F).step(1.0F));
  setting: private final BooleanSetting instaDrop = this.addSetting("insta-drop", new BooleanSetting("Insta Drop", false));
  setting: public final NumberSetting pitch40lowerBounds = this.addSetting(
  setting: "pitch40-lower-bounds", new NumberSetting("Pitch40 Lower Bounds", 180.0F, -128.0F, 360.0F).step(1.0F)
  setting: public final NumberSetting pitch40upperBounds = this.addSetting(
  setting: "pitch40-upper-bounds", new NumberSetting("Pitch40 Upper Bounds", 220.0F, -128.0F, 360.0F).step(1.0F)
  setting: public final NumberSetting pitch40rotationSpeedUp = this.addSetting(
  setting: "pitch40-rotate-speed-up", new NumberSetting("Pitch40 Rotate Speed Up", 5.45F, 1.0F, 20.0F).step(0.05F)
  setting: public final NumberSetting pitch40rotationSpeedDown = this.addSetting(
  setting: "pitch40-rotate-speed-down", new NumberSetting("Pitch40 Rotate Speed Down", 0.9F, 0.5F, 2.0F).step(0.05F)
  setting: public final BooleanSetting autoJump = this.addSetting("auto-jump", new BooleanSetting("Auto Jump", true));
  setting: public final ModeSetting yawLockMode = this.addSetting("yaw-lock", new ModeSetting("Yaw Lock", "Smart", "Smart", "Simple", "None"));
  setting: public final NumberSetting yaw = this.addSetting("yaw", new NumberSetting("Yaw", 0.0F, 0.0F, 360.0F).step(1.0F));
  setting: public final BooleanSetting lockPitch = this.addSetting("pitch-lock", new BooleanSetting("Pitch Lock", true));
  setting: public final NumberSetting pitch = this.addSetting("pitch", new NumberSetting("Pitch", 85.0F, 0.0F, 90.0F).step(1.0F));
  setting: public final BooleanSetting restart = this.addSetting("restart", new BooleanSetting("Restart", true));
  setting: public final NumberSetting restartDelay = this.addSetting("restart-delay", new NumberSetting("Restart Delay", 7.0F, 0.0F, 20.0F).step(1.0F));
  setting: public final BooleanSetting sprint = this.addSetting("sprint-constantly", new BooleanSetting("Sprint Constantly", true));
  setting: public final BooleanSetting manualTakeoff = this.addSetting("manual-takeoff", new BooleanSetting("Manual Takeoff", false));
  setting: public final BooleanSetting replace = this.addSetting("elytra-replace", new BooleanSetting("Elytra Replace", false));
  setting: public final NumberSetting replaceDurability = this.addSetting("replace-durability", new NumberSetting("Replace Durability", 2.0F, 1.0F, 431.0F).step(1.0F));
  setting: public final ModeSetting chestSwap = this.addSetting("chest-swap", new ModeSetting("Chest Swap", "Never", "Always", "Never", "WaitForGround"));
  setting: public final BooleanSetting autoReplenish = this.addSetting("replenish-fireworks", new BooleanSetting("Replenish Fireworks", false));
  setting: public final NumberSetting replenishSlot = this.addSetting("replenish-slot", new NumberSetting("Replenish Slot", 9.0F, 1.0F, 9.0F).step(1.0F));
  setting: public final BooleanSetting autoPilot = this.addSetting("auto-pilot", new BooleanSetting("Auto Pilot", false));
  setting: public final BooleanSetting useFireworks = this.addSetting("use-fireworks", new BooleanSetting("Use Fireworks", false));
  setting: public final NumberSetting autoPilotFireworkDelay = this.addSetting("firework-delay", new NumberSetting("Firework Delay", 8.0F, 1.0F, 20.0F).step(0.5F));
  setting: public final NumberSetting autoPilotMinimumHeight = this.addSetting(
  setting: "minimum-height", new NumberSetting("Minimum Height", 120.0F, -128.0F, 260.0F).step(1.0F)
- hooks: onDisable, onEnable

## docs/porting/anubis/ElytraSwapModule.java (13571 bytes, 352 lines)
- class: ElytraSwapModule extends ClientModule
- super-name: 'elytra-swap' args-tail: , "Elytra Swap", "Swaps between your chestplate and elytra with one key.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.KeySetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final KeySetting key = this.addSetting("key", new KeySetting("Key", -1));
  setting: private final BooleanSetting swapBackOnLanding = this.addSetting("swap-back-on-landing", new BooleanSetting("Swap Back on Landing", true));
  setting: private final NumberSetting landingDelay = this.addSetting("landing-delay", new NumberSetting("Landing Delay", 4.0F, 0.0F, 20.0F).step(1.0F));
- hooks: onDisable, onEnable

## docs/porting/anubis/EntityControlModule.java (4225 bytes, 92 lines)
- class: EntityControlModule extends ClientModule
- super-name: 'entity-control' args-tail: , "Entity Control", "Lets you control rideable entities without a saddle.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: private final BooleanSetting boats = this.addSetting("boats", new BooleanSetting("Boats", true));
  setting: private final BooleanSetting horses = this.addSetting("horses", new BooleanSetting("Horses", true));
  setting: private final BooleanSetting camels = this.addSetting("camels", new BooleanSetting("Camels", true));
  setting: private final BooleanSetting pigs = this.addSetting("pigs", new BooleanSetting("Pigs", true));
  setting: private final BooleanSetting striders = this.addSetting("striders", new BooleanSetting("Striders", true));
  setting: private final BooleanSetting nautiluses = this.addSetting("nautiluses", new BooleanSetting("Nautiluses", true));
  setting: private final BooleanSetting happyGhasts = this.addSetting("happy-ghasts", new BooleanSetting("Happy Ghasts", true));
  setting: private final BooleanSetting spoofSaddle = this.addSetting("spoof-saddle", new BooleanSetting("Spoof Saddle", false));
  setting: private final BooleanSetting maxJump = this.addSetting("max-jump", new BooleanSetting("Max Jump", true));
  setting: private final BooleanSetting lockYaw = this.addSetting("lock-yaw", new BooleanSetting("Lock Yaw", true));
  setting: private final BooleanSetting cancelServerPackets = this.addSetting("cancel-server-packets", new BooleanSetting("Cancel Server Packets", false));
- hooks: onDisable, onEnable

## docs/porting/anubis/EntityControlVehicleHook.java (7003 bytes, 178 lines)
- class: EntityControlVehicleHook extends -

## docs/porting/anubis/EntitySpeedModule.java (1687 bytes, 43 lines)
- class: EntitySpeedModule extends ClientModule
- super-name: 'entity-speed' args-tail: , "Entity Speed", "Makes you go faster horizontally when riding entities.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting horizontalSpeed = this.addSetting("horizontal-speed", new NumberSetting("Horizontal Speed", 10.0F, 0.0F, 50.0F).step(0.5F));
  setting: private final BooleanSetting onlyOnGround = this.addSetting("only-on-ground", new BooleanSetting("Only On Ground", false));
  setting: private final BooleanSetting inWater = this.addSetting("in-water", new BooleanSetting("In Water", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/EspModule.java (10838 bytes, 242 lines)
- class: EspModule extends ClientModule
- super-name: 'esp' args-tail: , "ESP", "Highlights players, hostile and passive mobs with outlines, boxes and tracers.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting sPlayers = this.addSetting("players", new BooleanSetting("Players", true));
  setting: private final BooleanSetting sMobs = this.addSetting("mobs", new BooleanSetting("Hostile Mobs", true));
  setting: private final BooleanSetting sAnimals = this.addSetting("animals", new BooleanSetting("Passive Mobs", false));
  setting: private final BooleanSetting sIgnoreSelf = this.addSetting("ignore-self", new BooleanSetting("Ignore Self", true));
  setting: private final BooleanSetting sBox = this.addSetting("box", new BooleanSetting("Box", true));
  setting: private final BooleanSetting sTracers = this.addSetting("tracers", new BooleanSetting("Tracers", true));
  setting: private final BooleanSetting sCustomTracerColor = this.addSetting("custom-tracer-color", new BooleanSetting("Custom Tracer Color", false));
  setting: private final ColorSetting sTracerColor = this.addSetting("tracer-color", new ColorSetting("Tracer Color", -1));
  setting: private final ModeSetting sShape = this.addSetting("shape", new ModeSetting("Shape", "Glow", "Glow", "Box", "Fill", "Both"));
  setting: private final NumberSetting sRange = this.addSetting("range", new NumberSetting("Range", 96.0F, 16.0F, 256.0F).step(1.0F));
  setting: private final NumberSetting sMaxEntities = this.addSetting("max-entities", new NumberSetting("Max Entities", 48.0F, 8.0F, 96.0F).step(1.0F));
  setting: private final ColorSetting sPlayerColor = this.addSetting("player-color", new ColorSetting("Player Color", -1));
  setting: private final BooleanSetting sFriends = this.addSetting("friends", new BooleanSetting("Highlight Friends", true));
  setting: private final ColorSetting sFriendColor = this.addSetting("friend-color", new ColorSetting("Friend Color", -10169601));
  setting: private final ColorSetting sMobColor = this.addSetting("mob-color", new ColorSetting("Hostile Color", -47814));
  setting: private final ColorSetting sAnimalColor = this.addSetting("animal-color", new ColorSetting("Passive Color", -13577896));
  setting: private final NumberSetting sFillAlpha = this.addSetting("fill-alpha", new NumberSetting("Fill Alpha", 0.3F, 0.0F, 1.0F).step(0.05F));
  setting: private final NumberSetting sLineWidth = this.addSetting("line-width", new NumberSetting("Line Width", 1.5F, 0.5F, 5.0F).step(0.5F));
- hooks: onDisable, onRender3D, onTick

## docs/porting/anubis/FakeLagModule.java (10665 bytes, 264 lines)
- class: FakeLagModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "Dynamic", "Dynamic", "Always"));
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Delay (ms)", 100.0F, 10.0F, 1000.0F).step(10.0F));
  setting: private final NumberSetting range = this.addSetting("range", new NumberSetting("Range", 6.0F, 3.0F, 12.0F).step(0.5F));
  setting: private final BooleanSetting render = this.addSetting("render", new BooleanSetting("Show Server Position", true));
- hooks: onDisable, onEnable, onPacketReceive, onPacketSend

## docs/porting/anubis/FakeLoadout.java (4379 bytes, 139 lines)
- class: FakeLoadout extends -

## docs/porting/anubis/FakeStats.java (26104 bytes, 736 lines)
- class: FakeStats extends ClientModule
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final StringSetting playerName = this.addSetting("name", new StringSetting("Name", ".gg/anubis"));
  setting: return new FakeStats.Stat(this.addSetting(name.toLowerCase(Locale.ROOT), new StringSetting(name, ".gg/anubis")), markers);
  setting: private record Stat(StringSetting value, String... markers) {
- hooks: onDisable, onEnable

## docs/porting/anubis/FastUseModule.java (2774 bytes, 67 lines)
- class: FastUseModule extends ClientModule
- super-name: 'fast-use' args-tail: , "Fast Use", "Places blocks and uses items faster while use is held.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Delay", 0.0F, 0.0F, 3.0F).step(1.0F));
  setting: private final BooleanSetting blocks = this.addSetting("blocks", new BooleanSetting("Blocks", true));
  setting: private final BooleanSetting items = this.addSetting("items", new BooleanSetting("Items", true));
- hooks: onTick

## docs/porting/anubis/FastXpModule.java (2432 bytes, 57 lines)
- class: FastXpModule extends ClientModule
- super-name: 'fastxp' args-tail: , "FastXP", "Throws experience bottles faster while use is held.", ModuleCategory.COMBAT
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Delay", 0.0F, 0.0F, 3.0F).step(1.0F));
- hooks: onTick

## docs/porting/anubis/FirstPersonArm.java (9837 bytes, 248 lines)
- class: FirstPersonArm extends -

## docs/porting/anubis/FloatingRelicsModule.java (31445 bytes, 759 lines)
- class: FloatingRelicsModule extends ClientModule
- super-name: 'floating-relics' args-tail: , "Floating Relics", "Glowing orbs float around you and leave a trail as they move.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting style = this.addSetting(
  setting: "style", new ModeSetting("Style", "Comet", "Comet", "Fireball", "Rainbow", "Neon", "Electric", "Sakura", "Void", "Aurora")
  setting: private final NumberSetting trailLength = this.addSetting("trail-length", new NumberSetting("Trail Length", 1.0F, 0.2F, 3.0F).step(0.1F));
  setting: private final NumberSetting count = this.addSetting("count", new NumberSetting("Count", 6.0F, 1.0F, 32.0F).step(1.0F));
  setting: private final NumberSetting size = this.addSetting("size", new NumberSetting("Size", 0.3F, 0.15F, 0.75F).step(0.05F));
  setting: private final NumberSetting spread = this.addSetting("spread", new NumberSetting("Spread", 2.6F, 1.2F, 6.0F).step(0.1F));
  setting: private final NumberSetting bounce = this.addSetting("bounce", new NumberSetting("Bounce", 0.6F, 0.1F, 0.95F).step(0.05F));
  setting: private final NumberSetting drift = this.addSetting("drift", new NumberSetting("Drift", 0.5F, 0.0F, 2.5F).step(0.1F));
  setting: private final BooleanSetting blocks = this.addSetting("block-bounce", new BooleanSetting("Block Bounce", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/FlyModule.java (13084 bytes, 316 lines)
- class: FlyModule extends ClientModule
- super-name: 'fly' args-tail: , "Fly", "Lets you fly.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting mode = this.addSetting("fly-mode", new ModeSetting("Mode", "Abilities", "Abilities", "Velocity"));
  setting: private final NumberSetting speed = this.addSetting("fly-speed", new NumberSetting("Speed", 0.1F, 0.0F, 10.0F).step(0.05F));
  setting: private final BooleanSetting verticalSpeedMatch = this.addSetting("vertical-speed-match", new BooleanSetting("Vertical Speed Match", false));
  setting: private final BooleanSetting noSneak = this.addSetting("no-sneak", new BooleanSetting("No Sneak", false));
  setting: private final ModeSetting antiKickMode = this.addSetting("anti-kick-mode", new ModeSetting("Anti Kick Mode", "Packet", "Normal", "Packet", "None"));
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Anti Kick Delay", 20.0F, 1.0F, 200.0F).step(1.0F));
  setting: private final NumberSetting offTime = this.addSetting("off-time", new NumberSetting("Anti Kick Off Time", 1.0F, 1.0F, 20.0F).step(1.0F));
- hooks: onDisable, onEnable

## docs/porting/anubis/FreecamModule.java (14928 bytes, 397 lines)
- class: FreecamModule extends ClientModule
- super-name: 'freecam' args-tail: , "Freecam", "Detached camera.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting speed = this.addSetting("speed", new NumberSetting("Speed", 1.0F, 0.1F, 50.0F).step(0.1F));
  setting: private final NumberSetting verticalSpeed = this.addSetting("vertical-speed", new NumberSetting("Vertical", 1.0F, 0.2F, 5.0F).step(0.05F));
  setting: private final BooleanSetting smoothing = this.addSetting("smoothing", new BooleanSetting("Smooth", true));
  setting: private final BooleanSetting showOwnBody = this.addSetting("show-own-body", new BooleanSetting("Body", true));
  setting: private final BooleanSetting showHands = this.addSetting("show-hands", new BooleanSetting("Hands", true));
  setting: private final BooleanSetting bodyFollowsKeys = this.addSetting("body-uses-movement-keys", new BooleanSetting("Keys Move Body", false));
  setting: private final BooleanSetting keepWalking = this.addSetting("keep-walking", new BooleanSetting("Keep Walking", true));
  setting: private final BooleanSetting scrollSpeed = this.addSetting("scroll-speed", new BooleanSetting("Scroll Speed", true));
  setting: private final BooleanSetting scrollResets = this.addSetting("scroll-resets", new BooleanSetting("Reset Scroll Speed", true));
  setting: private final NumberSetting chunkDistance = this.addSetting("chunk-distance", new NumberSetting("Chunks", 12.0F, 2.0F, 32.0F).step(1.0F));
  setting: NumberSetting speed = module.speed;
- hooks: onDisable, onEnable

## docs/porting/anubis/FreelookModule.java (4969 bytes, 123 lines)
- class: FreelookModule extends ClientModule
- super-name: 'freelook' args-tail: , "Freelook", "Turns the camera and the player separately.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "Player", "Player", "Camera"));
  setting: private final BooleanSetting togglePerspective = this.addSetting("toggle-perspective", new BooleanSetting("Toggle Perspective", true));
  setting: private final NumberSetting sensitivity = this.addSetting("camera-sensitivity", new NumberSetting("Camera Sensitivity", 8.0F, 0.0F, 10.0F).step(0.1F));
  setting: private final BooleanSetting arrows = this.addSetting("arrows-control-opposite", new BooleanSetting("Arrows Control Opposite", true));
  setting: private final NumberSetting arrowSpeed = this.addSetting("arrow-speed", new NumberSetting("Arrow Speed", 4.0F, 0.0F, 10.0F).step(0.5F));
- hooks: onDisable, onEnable

## docs/porting/anubis/FriendGuardModule.java (2452 bytes, 74 lines)
- class: FriendGuardModule extends ClientModule
- super-name: 'friend-guard' args-tail: , "Friend Guard", "Stops you from hitting players on your friends list.", ModuleCategory.COMBAT
- hooks: onDisable, onEnable

## docs/porting/anubis/FullbrightModule.java (733 bytes, 21 lines)
- class: FullbrightModule extends ClientModule
- super-name: 'fullbright' args-tail: , "Fullbright", "Brighten dark areas by overriding the client lightmap gamma.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting gamma = this.addSetting("gamma", new NumberSetting("Gamma", 8.0F, 1.0F, 16.0F).step(0.5F));

## docs/porting/anubis/GoliathRtpModule.java (6548 bytes, 185 lines)
- class: GoliathRtpModule extends ClientModule
- hooks: onDisable, onEnable, onTick

## docs/porting/anubis/Gui.java (5545 bytes, 174 lines)
- class: Gui extends -

## docs/porting/anubis/HandAuraModule.java (4667 bytes, 117 lines)
- class: HandAuraModule extends ClientModule
- super-name: 'hand-aura' args-tail: , "Hand Aura", "Adds a glowing outline to your hand and held item.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting colorMode = this.addSetting("color", new ModeSetting("Color", "Theme", "Theme", "Manual"));
  setting: private final ColorSetting glowColor = this.addSetting("glow-color", new ColorSetting("Glow Color", -13338378));
  setting: private final NumberSetting aura = this.addSetting("aura", new NumberSetting("Aura", 65.0F, 0.0F, 100.0F).step(5.0F));
  setting: private final NumberSetting reach = this.addSetting("reach", new NumberSetting("Reach", 8.0F, 2.0F, 20.0F).step(1.0F));
  setting: private final NumberSetting rim = this.addSetting("rim", new NumberSetting("Rim", 40.0F, 0.0F, 100.0F).step(5.0F));
  setting: private final NumberSetting sheen = this.addSetting("sheen", new NumberSetting("Sheen", 25.0F, 0.0F, 100.0F).step(5.0F));
  setting: private final ColorSetting sheenColor = this.addSetting("sheen-color", new ColorSetting("Sheen Color", -3153665));
  setting: private final BooleanSetting breathe = this.addSetting("breathe", new BooleanSetting("Breathe", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/HandAuraPass.java (7116 bytes, 180 lines)
- class: HandAuraPass extends -

## docs/porting/anubis/HandModelModule.java (3420 bytes, 83 lines)
- class: HandModelModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: private final ModeSetting items = this.addSetting("items", new ModeSetting("Items", "All Items", "All Items", "Weapons & Tools"));
  setting: private final BooleanSetting mainHand = this.addSetting("main-hand", new BooleanSetting("Main Hand", true));
  setting: private final BooleanSetting offHand = this.addSetting("off-hand", new BooleanSetting("Off Hand", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/HandsModule.java (6161 bytes, 140 lines)
- class: HandsModule extends ClientModule
- super-name: 'hand-pose' args-tail: , "Hand Pose", "Moves, rotates and resizes your first-person hands.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting link = this.addSetting("link-hands", new BooleanSetting("Link Hands", false));
  setting: private final ModeSetting editing = this.addSetting("editing", new ModeSetting("Editing", "Main Hand", "Main Hand", "Offhand"));
  setting: private final NumberSetting[] main = this.axes("main", true);
  setting: private final NumberSetting[] off = this.axes("off", false);
  setting: private final NumberSetting glide = this.addSetting("glide", new NumberSetting("Glide", 0.4F, 0.0F, 1.0F).step(0.05F));
  setting: this.addSetting("reset-hand", new ActionSetting("Reset Hand", this::resetEdited));
  setting: private NumberSetting[] axes(String prefix, boolean mainHand) {
  setting: NumberSetting[] axes = new NumberSetting[]{
  setting: this.addSetting(prefix + "-x", new NumberSetting("Offset X", REST[0], -1.0F, 1.0F).step(0.01F)),
  setting: this.addSetting(prefix + "-y", new NumberSetting("Offset Y", REST[1], -1.0F, 1.0F).step(0.01F)),
  setting: this.addSetting(prefix + "-z", new NumberSetting("Offset Z", REST[2], -1.0F, 1.0F).step(0.01F)),
  setting: this.addSetting(prefix + "-pitch", new NumberSetting("Pitch", REST[3], -180.0F, 180.0F).step(1.0F)),
  setting: this.addSetting(prefix + "-yaw", new NumberSetting("Yaw", REST[4], -180.0F, 180.0F).step(1.0F)),
  setting: this.addSetting(prefix + "-roll", new NumberSetting("Roll", REST[5], -180.0F, 180.0F).step(1.0F)),
  setting: this.addSetting(prefix + "-scale", new NumberSetting("Scale", REST[6], 0.3F, 2.0F).step(0.05F))
  setting: for (NumberSetting axis : axes) {
  setting: NumberSetting[] axes = !this.link.get() && !this.editing.is("Main Hand") ? this.off : this.main;
  setting: void step(NumberSetting[] target, boolean on, float rate) {
- hooks: onEnable

## docs/porting/anubis/HeadCosmeticModule.java (5517 bytes, 166 lines)
- class: HeadCosmeticModule extends ClientModule
- hooks: onDisable, onEnable

## docs/porting/anubis/HitParticlesModule.java (9504 bytes, 190 lines)
- class: HitParticlesModule extends ClientModule
- super-name: 'hit-particles' args-tail: , "Hit Particles", "Spawns particles where your hits land.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting type = this.addSetting(
  setting: "type", new ModeSetting("Type", "Crit", "Crit", "Magic Crit", "Spark", "Flame", "Soul Flame", "End Rod", "Totem", "Heart", "Dust")
  setting: private final NumberSetting amount = this.addSetting("amount", new NumberSetting("Amount", 10.0F, 1.0F, 40.0F).step(1.0F));
  setting: private final NumberSetting spread = this.addSetting("spread", new NumberSetting("Spread", 1.0F, 0.25F, 3.0F).step(0.25F));
  setting: private final ModeSetting origin = this.addSetting("origin", new ModeSetting("Origin", "Impact", "Impact", "Body"));
  setting: private final BooleanSetting onlyCrits = this.addSetting("only-crits", new BooleanSetting("Only Crits", false));
  setting: private final ModeSetting targets = this.addSetting("targets", new ModeSetting("Targets", "Living", "Living", "Players", "All"));
  setting: private final ModeSetting dustColorMode = this.addSetting("dust-color-mode", new ModeSetting("Color", "Accent", "Custom", "Accent"));
  setting: private final ColorSetting dustColor = this.addSetting("dust-color", new ColorSetting("Custom Color", -657929));
  setting: private final NumberSetting dustSize = this.addSetting("dust-size", new NumberSetting("Dust Size", 1.0F, 0.5F, 2.0F).step(0.1F));
- hooks: onEnable

## docs/porting/anubis/HoleEspModule.java (38742 bytes, 867 lines)
- class: HoleEspModule extends ClientModule
- super-name: 'hole-esp' args-tail: , "Hole ESP", "Highlights holes, tunnels, and staircases.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting sMode = this.addSetting(
  setting: "detection", new ModeSetting("Detection", "Holes", "Holes", "All", "Holes + Tunnels", "Holes + Stairs", "Tunnels + Stairs", "Tunnels", "Stairs")
  setting: private final NumberSetting sScanRadius = this.addSetting("scan-radius", new NumberSetting("Scan Radius", 8.0F, 1.0F, 24.0F).step(1.0F));
  setting: private final NumberSetting sChunksPerTick = this.addSetting("chunks-tick", new NumberSetting("Chunks/Tick", 64.0F, 1.0F, 100.0F).step(1.0F));
  setting: private final NumberSetting sScanBudgetMs = this.addSetting("scan-budget-ms", new NumberSetting("Scan Budget ms", 3.0F, 1.0F, 10.0F).step(1.0F));
  setting: private final BooleanSetting sAirOnly = this.addSetting("only-air-blocks", new BooleanSetting("Only Air Blocks", true));
  setting: private final NumberSetting sMinYOffset = this.addSetting("min-y-offset", new NumberSetting("Min Y Offset", 0.0F, 0.0F, 319.0F).step(1.0F));
  setting: private final NumberSetting sMaxYOffset = this.addSetting("max-y-offset", new NumberSetting("Max Y Offset", 0.0F, 0.0F, 319.0F).step(1.0F));
  setting: private final NumberSetting sMinHoleDepth = this.addSetting("min-hole-depth", new NumberSetting("Min Hole Depth", 4.0F, 1.0F, 20.0F).step(1.0F));
  setting: private final NumberSetting sMinTunnelLength = this.addSetting("min-tunnel-length", new NumberSetting("Min Tunnel Length", 3.0F, 1.0F, 20.0F).step(1.0F));
  setting: private final NumberSetting sMinTunnelHeight = this.addSetting("min-tunnel-height", new NumberSetting("Min Tunnel Height", 2.0F, 1.0F, 10.0F).step(1.0F));
  setting: private final NumberSetting sMaxTunnelHeight = this.addSetting("max-tunnel-height", new NumberSetting("Max Tunnel Height", 3.0F, 2.0F, 10.0F).step(1.0F));
  setting: private final NumberSetting sMinStairLength = this.addSetting("min-stair-length", new NumberSetting("Min Stair Length", 3.0F, 1.0F, 20.0F).step(1.0F));
  setting: private final NumberSetting sMinStairHeight = this.addSetting("min-stair-height", new NumberSetting("Min Stair Height", 3.0F, 2.0F, 10.0F).step(1.0F));
  setting: private final NumberSetting sMaxStairHeight = this.addSetting("max-stair-height", new NumberSetting("Max Stair Height", 5.0F, 2.0F, 10.0F).step(1.0F));
  setting: private final BooleanSetting sFill = this.addSetting("fill", new BooleanSetting("Fill", true));
  setting: private final BooleanSetting sOutline = this.addSetting("outline", new BooleanSetting("Outline", true));
  setting: private final NumberSetting sLineWidth = this.addSetting("line-width", new NumberSetting("Line Width", 1.5F, 0.5F, 5.0F).step(0.5F));
  setting: private final ColorSetting sHoleLine = this.addSetting("1x1-line", new ColorSetting("1x1 Line", 1291845631));
  setting: private final ColorSetting sHoleFill = this.addSetting("1x1-fill", new ColorSetting("1x1 Fill", 1342177279));
  setting: private final ColorSetting sHole3Line = this.addSetting("3x1-line", new ColorSetting("3x1 Line", 644245094));
  setting: private final ColorSetting sHole3Fill = this.addSetting("3x1-fill", new ColorSetting("3x1 Fill", 644245094));
  setting: private final ColorSetting sTunnelLine = this.addSetting("tunnel-line", new ColorSetting("Tunnel Line", 1593835775));
  setting: private final ColorSetting sTunnelFill = this.addSetting("tunnel-fill", new ColorSetting("Tunnel Fill", 503316735));
  setting: private final ColorSetting sStairLine = this.addSetting("stair-line", new ColorSetting("Stair Line", 1610547455));
  setting: private final ColorSetting sStairFill = this.addSetting("stair-fill", new ColorSetting("Stair Fill", 520028415));
  setting: private static float value(NumberSetting setting, float fallback) {
  setting: private static int color(ColorSetting setting, int fallback) {
- hooks: onBlockUpdate, onDisable, onEnable, onPacketApplied, onRender3D, onTick

## docs/porting/anubis/HotkeysModule.java (749 bytes, 24 lines)
- class: HotkeysModule extends ClientModule
- super-name: 'hotkeys' args-tail: , "Hotkeys", "Lists the modules you have bound to a key, and their keys.", ModuleCategory.CLIENT

## docs/porting/anubis/HoverTotemModule.java (3017 bytes, 61 lines)
- class: HoverTotemModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting hotbarRefill = this.addSetting("hotbar-refill", new BooleanSetting("Hotbar Refill", false));
  setting: private final NumberSetting hotbarSlot = this.addSetting("hotbar-slot", new NumberSetting("Hotbar Slot", 1.0F, 1.0F, 9.0F).step(1.0F));
- hooks: onTick

## docs/porting/anubis/HudModule.java (7122 bytes, 180 lines)
- class: HudModule extends ClientModule
- super-name: 'hud' args-tail: , "HUD", "Module list, coordinates and status overlays.", ModuleCategory.CLIENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: private final BooleanSetting coordinates = this.addSetting("coordinates", new BooleanSetting("Overworld Coords", true));
  setting: private final BooleanSetting netherCoordinates = this.addSetting("nether-coordinates", new BooleanSetting("Nether Coords", true));
  setting: private final BooleanSetting ping = this.addSetting("ping", new BooleanSetting("Ping", true));
  setting: private final BooleanSetting fps = this.addSetting("fps", new BooleanSetting("FPS", true));
  setting: private final BooleanSetting clock = this.addSetting("clock", new BooleanSetting("Clock", true));
  setting: private final BooleanSetting logo = this.addSetting("logo", new BooleanSetting("Logo", true));
  setting: private final BooleanSetting moduleList = this.addSetting("module-list", new BooleanSetting("Module List", true));
  setting: private final BooleanSetting potions = this.addSetting("potions", new BooleanSetting("Potions", true));
  setting: private final BooleanSetting targetCard = this.addSetting("target-card", new BooleanSetting("Target HUD", true));
  setting: private final BooleanSetting targetPlayersOnly = this.addSetting("target-players-only", new BooleanSetting("Players Only", false));
  setting: private final BooleanSetting targetOnLook = this.addSetting("target-on-look", new BooleanSetting("Show On Look", false));
  setting: private final BooleanSetting targetGear = this.addSetting("target-gear", new BooleanSetting("Show Gear", true));
  setting: private final BooleanSetting armorStatus = this.addSetting("armor-status", new BooleanSetting("Armor HUD", true));
  setting: private final ModeSetting armorLayout = this.addSetting("armor-layout", new ModeSetting("Armor Layout", "Row", "Row", "Column"));
  setting: private final ModeSetting armorWear = this.addSetting("armor-wear", new ModeSetting("Wear As", "Gauge", "Gauge", "Percent", "Gauge + Percent"));
  setting: private final BooleanSetting armorHands = this.addSetting("armor-hands", new BooleanSetting("Include Hands", false));
  setting: private final BooleanSetting itemCooldowns = this.addSetting("item-cooldowns", new BooleanSetting("Cooldown", true));
  setting: private final ModeSetting cooldownDial = this.addSetting("cooldown-dial", new ModeSetting("Cooldown Dial", "Halo", "Halo", "Sandbar"));
  setting: private final ModeSetting toastStyle = this.addSetting("toast-style", new ModeSetting("Toast Style", "Bar", "Bar", "Card", "Chip"));
  setting: private final BooleanSetting shadow = this.addSetting("shadow", new BooleanSetting("Shadow", true));
  setting: private final BooleanSetting customAccent = this.addSetting("custom-accent", new BooleanSetting("Custom Accent", false));
  setting: private final ColorSetting accentColor = this.addSetting("accent-color", new ColorSetting("Accent Color", -13338378));

## docs/porting/anubis/HudOverlayProvider.java (304 bytes, 13 lines)

## docs/porting/anubis/HurtClock.java (7216 bytes, 182 lines)
- class: HurtClock extends -

## docs/porting/anubis/InspectAnimation.java (8437 bytes, 229 lines)
- class: InspectAnimation extends -

## docs/porting/anubis/ItemColorListSetting.java (14305 bytes, 376 lines)
- class: ItemColorListSetting extends Setting
  setting: return new ItemColorListSetting("Item Colors", ItemColorListSetting::buildDefaultEntries, new float[]{1.0F, 1.0F, 1.0F, 0.8F});

## docs/porting/anubis/ItemEspModule.java (3222 bytes, 76 lines)
- class: ItemEspModule extends ClientModule
- super-name: 'item-esp' args-tail: , "Item ESP", "Highlights selected dropped items with model outlines and tracers.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting sRange = this.addSetting("range", new NumberSetting("Range", 128.0F, 10.0F, 512.0F).step(1.0F));
  setting: private final BooleanSetting sOutline = this.addSetting("outline", new BooleanSetting("Outline", true));
  setting: private final BooleanSetting sTracers = this.addSetting("tracers", new BooleanSetting("Tracers", false));
- hooks: onRender3D

## docs/porting/anubis/JesusModule.java (16680 bytes, 363 lines)
- class: JesusModule extends ClientModule
- super-name: 'jesus' args-tail: , "Jesus", "Walk on liquids and powder snow like Jesus.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting powderSnow = this.addSetting("powder-snow", new BooleanSetting("Powder Snow", true));
  setting: private final BooleanSetting ncpBypass = this.addSetting("ncp-bypass", new BooleanSetting("NCP Bypass", false));
  setting: private final BooleanSetting slowDown = this.addSetting("slow-down", new BooleanSetting("Slow Down", false));
  setting: private final ModeSetting waterMode = this.addSetting("water-mode", new ModeSetting("Water Mode", "Solid", "Solid", "Ignore"));
  setting: private final BooleanSetting dipIfBurning = this.addSetting("dip-if-burning", new BooleanSetting("Dip If Burning", true));
  setting: private final BooleanSetting dipOnSneakWater = this.addSetting("water-dip-on-sneak", new BooleanSetting("Water Dip On Sneak", true));
  setting: private final BooleanSetting dipOnFallWater = this.addSetting("water-dip-on-fall", new BooleanSetting("Water Dip On Fall", true));
  setting: private final NumberSetting dipFallHeightWater = this.addSetting(
  setting: "water-dip-fall-height", new NumberSetting("Water Dip Fall Height", 4.0F, 1.0F, 255.0F).step(1.0F)
  setting: private final ModeSetting lavaMode = this.addSetting("lava-mode", new ModeSetting("Lava Mode", "Solid", "Solid", "Ignore"));
  setting: private final BooleanSetting dipIfFireResistant = this.addSetting("dip-if-resistant", new BooleanSetting("Dip If Resistant", true));
  setting: private final BooleanSetting dipOnSneakLava = this.addSetting("lava-dip-on-sneak", new BooleanSetting("Lava Dip On Sneak", true));
  setting: private final BooleanSetting dipOnFallLava = this.addSetting("lava-dip-on-fall", new BooleanSetting("Lava Dip On Fall", true));
  setting: private final NumberSetting dipFallHeightLava = this.addSetting(
  setting: "lava-dip-fall-height", new NumberSetting("Lava Dip Fall Height", 4.0F, 1.0F, 255.0F).step(1.0F)
- hooks: onDisable, onEnable

## docs/porting/anubis/JumpCirclesModule.java (19572 bytes, 475 lines)
- class: JumpCirclesModule extends ClientModule
- super-name: 'jump-circles' args-tail: , "Jump Circles", "Draws a fading Anubis ring where you jump.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting colorMode = this.addSetting("color-mode", new ModeSetting("Color", "Accent", "Accent", "Custom"));
  setting: private final ColorSetting color = this.addSetting("color", new ColorSetting("Custom Color", -1853860));
  setting: private final NumberSetting size = this.addSetting("size", new NumberSetting("Size", 1.2F, 0.5F, 3.0F).step(0.1F));
  setting: private final NumberSetting duration = this.addSetting("duration", new NumberSetting("Duration", 1.0F, 0.3F, 3.0F).step(0.1F));
  setting: private final BooleanSetting logo = this.addSetting("logo", new BooleanSetting("Logo", true));
  setting: private final BooleanSetting others = this.addSetting("others", new BooleanSetting("Others", false));
- hooks: onDisable, onEnable

## docs/porting/anubis/JumpResetModule.java (2178 bytes, 59 lines)
- class: JumpResetModule extends ClientModule
- super-name: 'jump-reset' args-tail: , "Jump Reset", "Jumps the tick knockback lands to take less of it.", ModuleCategory.COMBAT
- hooks: onDisable, onPacketApplied, onTick

## docs/porting/anubis/KeySetting.java (1176 bytes, 47 lines)
- class: KeySetting extends Setting
  setting: public final class KeySetting extends Setting {
  setting: public KeySetting(String name, int defaultKey) {

## docs/porting/anubis/KeyThrowModule.java (5777 bytes, 133 lines)
- class: KeyThrowModule extends ClientModule
- super-name: 'key-throw' args-tail: , "Key Throw", "Throws a pearl or a wind charge with a key and swaps back.", ModuleCategory.COMBAT
  setting: import net.anubis.client.module.setting.KeySetting;
  setting: private final KeySetting pearlKey = this.addSetting("pearl-key", new KeySetting("Pearl Key", -1));
  setting: private final KeySetting windChargeKey = this.addSetting("wind-charge-key", new KeySetting("Wind Charge Key", -1));
- hooks: onDisable, onEnable

## docs/porting/anubis/KillAuraModule.java (13356 bytes, 292 lines)
- class: KillAuraModule extends ClientModule
- super-name: 'kill-aura' args-tail: , "Kill Aura", "Attacks nearby targets without moving your camera.", ModuleCategory.COMBAT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: private final BooleanSetting players = this.addSetting("players", new BooleanSetting("Players", true));
  setting: private final BooleanSetting hostiles = this.addSetting("hostiles", new BooleanSetting("Hostiles", false));
  setting: private final ModeSetting priority = this.addSetting("priority", new ModeSetting("Priority", "Distance", "Distance", "Health", "Angle"));
  setting: private final ModeSetting crits = this.addSetting("crits", new ModeSetting("Crits", "Wait", "Off", "Wait", "Jump"));
- hooks: onDisable, onTick

## docs/porting/anubis/KnifeMaterial.java (2939 bytes, 70 lines)
- class: KnifeMaterial extends -

## docs/porting/anubis/KnifeMesh.java (9580 bytes, 251 lines)
- class: KnifeMesh extends -

## docs/porting/anubis/KnifeModels.java (10747 bytes, 307 lines)
- class: KnifeModels extends -

## docs/porting/anubis/KnifeSkin.java (20284 bytes, 430 lines)
- class: KnifeSkin extends -

## docs/porting/anubis/KnockbackDelayModule.java (6151 bytes, 149 lines)
- class: KnockbackDelayModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting chance = this.addSetting("chance", new NumberSetting("Chance (%)", 40.0F, 0.0F, 100.0F).step(5.0F));
  setting: private final NumberSetting airMin = this.addSetting("air-min", new NumberSetting("Air Delay Min (ms)", 50.0F, 0.0F, 500.0F).step(10.0F));
  setting: private final NumberSetting airMax = this.addSetting("air-max", new NumberSetting("Air Delay Max (ms)", 100.0F, 0.0F, 500.0F).step(10.0F));
  setting: private final NumberSetting groundMin = this.addSetting("ground-min", new NumberSetting("Ground Delay Min (ms)", 200.0F, 0.0F, 1000.0F).step(10.0F));
  setting: private final NumberSetting groundMax = this.addSetting("ground-max", new NumberSetting("Ground Delay Max (ms)", 250.0F, 0.0F, 1000.0F).step(10.0F));
  setting: private final BooleanSetting waterCheck = this.addSetting("water-check", new BooleanSetting("Not In Water", false));
  setting: private final BooleanSetting onlyFights = this.addSetting("only-fights", new BooleanSetting("Only Near Enemies", true));
- hooks: onDisable, onEnable, onPacketReceive

## docs/porting/anubis/LegitAutoToolModule.java (10106 bytes, 285 lines)
- class: LegitAutoToolModule extends ClientModule
- super-name: 'legit-auto-tool' args-tail: , "Legit Auto Tool", "Auto tool that only switches hotbar slots like a player.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: private final BooleanSetting drill = this.addSetting("use-drill-for-instabreak", new BooleanSetting("Drill Instabreak", true));
  setting: private final BooleanSetting delayed = this.addSetting("delay", new BooleanSetting("Delay", true));
- hooks: onDisable, onEnable, onTick

## docs/porting/anubis/LightEspModule.java (9717 bytes, 247 lines)
- class: LightEspModule extends ClientModule
- super-name: 'light-debug' args-tail: , "Light Debug", "Highlights artificial light underground.", ModuleCategory.BASE_RAID
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting sRadius = this.addSetting("render-radius", new NumberSetting("Render Radius", 8.0F, 1.0F, 16.0F).step(1.0F));
  setting: private final NumberSetting sMinLight = this.addSetting("min-light", new NumberSetting("Min Light", 5.0F, 1.0F, 15.0F).step(1.0F));
  setting: private final BooleanSetting sDenoise = this.addSetting("denoise", new BooleanSetting("Denoise", true));
  setting: private final ColorSetting sColor = this.addSetting("color", new ColorSetting("Color", -2130719744));
  setting: private static int num(NumberSetting s, int fallback) {
- hooks: onDisable, onEnable, onRender3D, onTick

## docs/porting/anubis/LootGuard.java (3304 bytes, 89 lines)
- class: LootGuard extends -

## docs/porting/anubis/LootLatch.java (3472 bytes, 97 lines)
- class: LootLatch extends -

## docs/porting/anubis/LowHealthWarningModule.java (7791 bytes, 171 lines)
- class: LowHealthWarningModule extends ClientModule
- super-name: 'low-health-warning' args-tail: , "Low Health Warning", "Flashes the screen edges when your health is low.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting warnBelow = this.addSetting("warn-below", new NumberSetting("Warn Below", 7.0F, 2.0F, 20.0F).step(1.0F));
  setting: private final BooleanSetting countAbsorption = this.addSetting("count-absorption", new BooleanSetting("Count Absorption", true));
  setting: private final ModeSetting pulse = this.addSetting("pulse", new ModeSetting("Pulse", "Heartbeat", "Heartbeat", "Breath", "Steady"));
  setting: private final NumberSetting intensity = this.addSetting("intensity", new NumberSetting("Intensity", 0.7F, 0.2F, 1.0F).step(0.05F));
  setting: private final NumberSetting reach = this.addSetting("reach", new NumberSetting("Reach", 0.16F, 0.06F, 0.35F).step(0.01F));
  setting: private final BooleanSetting edgeLine = this.addSetting("edge-line", new BooleanSetting("Edge Line", true));
  setting: private final ModeSetting colorMode = this.addSetting("color", new ModeSetting("Color", "Theme", "Theme", "Manual"));
  setting: private final ColorSetting glowColor = this.addSetting("glow-color", new ColorSetting("Glow Color", -13338378));
  setting: private final ColorSetting edgeColor = this.addSetting("edge-color", new ColorSetting("Edge Color", -5650177));
- hooks: onDisable, onEnable, renderHudOverlay

## docs/porting/anubis/MaceModule.java (12063 bytes, 259 lines)
- class: MaceModule extends ClientModule
- super-name: 'mace' args-tail: , "Mace", "Swaps to the strongest mace for smash hits, with an optional smash assist.", ModuleCategory.COMBAT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting autoSwap = this.addSetting("auto-swap", new BooleanSetting("Auto Swap", true));
  setting: private final ModeSetting pick = this.addSetting("pick", new ModeSetting("Pick", "Damage", "Damage", "Wind Burst"));
  setting: private final BooleanSetting breachSwap = this.addSetting("breach-swap", new BooleanSetting("Breach Swap", false));
  setting: private final BooleanSetting swapBack = this.addSetting("swap-back", new BooleanSetting("Swap Back", true));
  setting: private final BooleanSetting smashAssist = this.addSetting("smash-assist", new BooleanSetting("Smash Assist", false));
  setting: private final ModeSetting smashTiming = this.addSetting("smash-timing", new ModeSetting("Smash Timing", "Delayed", "Direct", "Delayed"));
  setting: private final NumberSetting minFall = this.addSetting("min-fall", new NumberSetting("Min Fall", 3.0F, 1.5F, 30.0F).step(0.5F));
  setting: private final BooleanSetting mobs = this.addSetting("mobs", new BooleanSetting("Mobs", false));
- hooks: onDisable, onSmashTick, onTick

## docs/porting/anubis/MacroWorker.java (4063 bytes, 143 lines)
- class: MacroWorker extends -

## docs/porting/anubis/MediaBaseFinderModule.java (13687 bytes, 336 lines)
- class: MediaBaseFinderModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting reportEmpty = this.addSetting("report-empty", new BooleanSetting("Report Empty Goliaths", true));
  setting: private final BooleanSetting statusBox = this.addSetting("status-box", new BooleanSetting("Status Box", true));
  setting: private final NumberSetting scale = this.addSetting("scale", new NumberSetting("Scale", 1.0F, 0.5F, 3.0F).step(0.05F));
  setting: private final NumberSetting opacity = this.addSetting("opacity", HudPanel.opacitySetting());
- hooks: onDisable, onEnable, onPacketReceiveNetty, onPacketSend, onRender2D, onTick, renderHudOverlay

## docs/porting/anubis/MeleeAttacks.java (16007 bytes, 415 lines)
- class: MeleeAttacks extends -

## docs/porting/anubis/ModeSetting.java (2354 bytes, 89 lines)
- class: ModeSetting extends Setting
  setting: public final class ModeSetting extends Setting {
  setting: public ModeSetting(String name, String defaultMode, String... modes) {

## docs/porting/anubis/ModuleCategory.java (3584 bytes, 103 lines)
- class: ModuleCategory extends -

## docs/porting/anubis/ModuleList.java (2939 bytes, 103 lines)
- class: ModuleList extends AbstractList

## docs/porting/anubis/ModuleProvider.java (252 bytes, 13 lines)

## docs/porting/anubis/ModuleRegistry.java (10126 bytes, 282 lines)
- class: ModuleRegistry extends -

## docs/porting/anubis/ModuleRevision.java (533 bytes, 23 lines)
- class: ModuleRevision extends -

## docs/porting/anubis/MotionBlurModule.java (1471 bytes, 48 lines)
- class: MotionBlurModule extends ClientModule
- super-name: 'motion-blur' args-tail: , "Motion Blur", "Adds motion blur when you turn.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting strength = this.addSetting("strength", new NumberSetting("Strength", 50.0F, 10.0F, 90.0F).step(5.0F));
- hooks: onDisable, onEnable

## docs/porting/anubis/MotionBlurPass.java (6223 bytes, 160 lines)
- class: MotionBlurPass extends -

## docs/porting/anubis/NameMatcher.java (8575 bytes, 262 lines)
- class: NameMatcher extends -

## docs/porting/anubis/NameProtectModule.java (19721 bytes, 548 lines)
- class: NameProtectModule extends ClientModule
- super-name: 'name-protect' args-tail: , "Name Protect", "Shows aliases instead of player names on your screen.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final StringSetting selfAlias = this.addSetting("self-alias", new StringSetting("Your Alias", "You"));
  setting: private final StringSetting extraNames = this.addSetting("extra-names", new StringSetting("Extra Names", ""));
  setting: private final ModeSetting others = this.addSetting("others", new ModeSetting("Others", "Keep", "Keep", "Same Label", "Numbered"));
  setting: private final ModeSetting othersLabel = this.addSetting("others-label", new ModeSetting("Others Label", "Player", "Player", "Anonymous", "Unknown"));
- hooks: onDisable, onEnable

## docs/porting/anubis/NametagsModule.java (21358 bytes, 453 lines)
- class: NametagsModule extends ClientModule
- super-name: 'nametags' args-tail: , "Nametags", "Player nametags with held items, armour, health, ping and distance.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting sPing = this.addSetting("ping", new BooleanSetting("Ping", true));
  setting: private final BooleanSetting sHeldItems = this.addSetting("held-items", new BooleanSetting("Held Items", true));
  setting: private final BooleanSetting sSeenItems = this.addSetting("seen-items", new BooleanSetting("Seen Items", true));
  setting: private final BooleanSetting sArmor = this.addSetting("armor", new BooleanSetting("Armor", true));
  setting: private final BooleanSetting sDurability = this.addSetting("durability", new BooleanSetting("Durability", true));
  setting: private final BooleanSetting sHealth = this.addSetting("health", new BooleanSetting("Health", true));
  setting: private final BooleanSetting sHideVanilla = this.addSetting("hide-vanilla", new BooleanSetting("Hide Vanilla", true));
  setting: private final BooleanSetting sItems = this.addSetting("items", new BooleanSetting("Dropped Items", true));
  setting: private final NumberSetting sRange = this.addSetting("range", new NumberSetting("Range", 128.0F, 8.0F, 512.0F).step(1.0F));
  setting: private final NumberSetting sMaxTags = this.addSetting("max-tags", new NumberSetting("Max Tags", 64.0F, 1.0F, 64.0F).step(1.0F));
  setting: private final NumberSetting sScale = this.addSetting("scale", new NumberSetting("Scale", 1.0F, 0.5F, 2.0F).step(0.1F));
  setting: private final NumberSetting sMinScale = this.addSetting("min-scale", new NumberSetting("Min Scale", 0.55F, 0.3F, 1.0F).step(0.05F));
  setting: private final NumberSetting sBackgroundAlpha = this.addSetting("background-alpha", new NumberSetting("Background Alpha", 0.45F, 0.0F, 1.0F).step(0.05F));
- hooks: onRender2D, onTick

## docs/porting/anubis/NetheriteFinderModule.java (8827 bytes, 195 lines)
- class: NetheriteFinderModule extends ClientModule
- super-name: 'netherite-finder' args-tail: , "Netherite Finder", "Boxes Nether chunk sections hiding ancient debris.", ModuleCategory.DONUT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ColorSetting color = this.addSetting("color", new ColorSetting("Near Color", -34304));
  setting: private final ColorSetting farColor = this.addSetting("far-color", new ColorSetting("Far Color", -11688961));
  setting: private final NumberSetting fade = this.addSetting("fade-distance", new NumberSetting("Fade Distance", 192.0F, 32.0F, 512.0F).step(8.0F));
  setting: private final NumberSetting range = this.addSetting("range", new NumberSetting("Range", 512.0F, 64.0F, 1024.0F).step(1.0F));
  setting: private final BooleanSetting tracers = this.addSetting("tracers", new BooleanSetting("Chunk Tracers", true));
  setting: private final NumberSetting tracerCount = this.addSetting("tracer-count", new NumberSetting("Tracer Count", 3.0F, 1.0F, 8.0F).step(1.0F));
  setting: private final BooleanSetting advanced = this.addSetting("advanced-finder", new BooleanSetting("Advanced Finder", false));
  setting: private final BooleanSetting showProbes = this.addSetting("show-probes", new BooleanSetting("Show Probes", true));
  setting: private final ModeSetting probeStyle = this.addSetting("probe-style", new ModeSetting("Probe Style", "Dots", "Dots", "Cubes", "Pulses"));
  setting: private final NumberSetting missingFrom = this.addSetting("missing-from", new NumberSetting("Mark Missing From %", 60.0F, 30.0F, 100.0F).step(5.0F));
- hooks: onDisable, onEnable, onRender3D, onTick, renderHudOverlay

## docs/porting/anubis/NetheriteVisuals.java (15688 bytes, 358 lines)
- class: NetheriteVisuals extends -

## docs/porting/anubis/NoInvLeakModule.java (10062 bytes, 263 lines)
- class: NoInvLeakModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: private final ModeSetting style = this.addSetting("style", new ModeSetting("Style", "Totem", "Totem", "Random", "Empty"));
  setting: private final BooleanSetting fillEmpty = this.addSetting("fill-empty", new BooleanSetting("Fill Empty Slots", true));
  setting: private final BooleanSetting streamOnly = this.addSetting("stream-only", new BooleanSetting("Stream Only", false));
  setting: private final BooleanSetting borderless = this.addSetting("borderless-fullscreen", new BooleanSetting("Borderless Fullscreen", true));
  setting: private final BooleanSetting tooltips = this.addSetting("hide-tooltips", new BooleanSetting("Hide Tooltips", true));
  setting: private final BooleanSetting itemName = this.addSetting("hide-item-name", new BooleanSetting("Hide Item Name", true));
  setting: private final BooleanSetting selectedSlot = this.addSetting("hide-selected-slot", new BooleanSetting("Hide Selected Slot", true));
  setting: private final BooleanSetting hud = this.addSetting("anubis-hud", new BooleanSetting("Anubis HUD", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/NoJumpDelayModule.java (1317 bytes, 40 lines)
- class: NoJumpDelayModule extends ClientModule
- super-name: 'no-jump-delay' args-tail: , "No Jump Delay", "Removes the delay between jumps.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting cooldown = this.addSetting("cooldown", new NumberSetting("Cooldown", 0.0F, 0.0F, 9.0F).step(1.0F));
  setting: private final NumberSetting variance = this.addSetting("variance", new NumberSetting("Variance", 0.0F, 0.0F, 4.0F).step(1.0F));
- hooks: onDisable, onEnable

## docs/porting/anubis/NoRenderModule.java (3636 bytes, 78 lines)
- class: NoRenderModule extends ClientModule
- super-name: 'no-render' args-tail: , "No Render", "Hide selected overlays, screen effects and entity renders.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: private final BooleanSetting sFireOverlay = this.addSetting("fire-overlay", new BooleanSetting("Fire Overlay", true));
  setting: private final BooleanSetting sTotemAnimation = this.addSetting("totem-animation", new BooleanSetting("Totem Animation", true));
  setting: private final BooleanSetting sPumpkinPowderSnow = this.addSetting("pumpkin-powder-snow", new BooleanSetting("Pumpkin & Powder Snow", true));
  setting: private final BooleanSetting sNauseaPortal = this.addSetting("nausea-portal", new BooleanSetting("Nausea & Portal", true));
  setting: private final BooleanSetting sBlindnessDarkness = this.addSetting("blindness-darkness", new BooleanSetting("Blindness & Darkness", true));
  setting: private final BooleanSetting sSpawnerMob = this.addSetting("spawner-mob", new BooleanSetting("Spawner Mob", true));
  setting: private final BooleanSetting sFallingBlocks = this.addSetting("falling-blocks", new BooleanSetting("Falling Blocks", false));
  setting: private final BooleanSetting sWeather = this.addSetting("weather", new BooleanSetting("Weather", true));
  setting: private final BooleanSetting sLavaFog = this.addSetting("lava-fog", new BooleanSetting("Lava Fog", true));
  setting: private final BooleanSetting sEntityFire = this.addSetting("entity-fire", new BooleanSetting("Entity Fire", false));

## docs/porting/anubis/NumberSetting.java (4329 bytes, 152 lines)
- class: NumberSetting extends Setting
  setting: public final class NumberSetting extends Setting {
  setting: public NumberSetting(String name, float value, float min, float max) {
  setting: public NumberSetting step(float step) {

## docs/porting/anubis/OffhandRefill.java (8207 bytes, 232 lines)
- class: OffhandRefill extends -

## docs/porting/anubis/OrderAhBot.java (5161 bytes, 141 lines)
- class: OrderAhBot extends -

## docs/porting/anubis/OrderAhSellerModule.java (12548 bytes, 254 lines)
- class: OrderAhSellerModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final ModeSetting productSlot = this.addSetting("product", new ModeSetting("Product", "1", "1", "2", "3", "4", "5"));
  setting: private final StringSetting[] items = new StringSetting[5];
  setting: private final StringSetting[] minPrices = new StringSetting[5];
  setting: private final StringSetting[] enchants = new StringSetting[5];
  setting: private final BooleanSetting[] restock = new BooleanSetting[5];
  setting: private final StringSetting[] orderAmounts = new StringSetting[5];
  setting: private final ModeSetting[] priceModes = new ModeSetting[5];
  setting: private final StringSetting[] fixedPrices = new StringSetting[5];
  setting: private final StringSetting[] bidIncrements = new StringSetting[5];
  setting: private final StringSetting[] maxPrices = new StringSetting[5];
  setting: private final StringSetting undercut;
  setting: private final NumberSetting priceCheck;
  setting: private final NumberSetting salesCheck;
  setting: private final NumberSetting perListing;
  setting: private final NumberSetting maxListings;
  setting: private final NumberSetting listingDelay;
  setting: private final NumberSetting relistGap;
  setting: private final NumberSetting ignoreDrops;
  setting: private final NumberSetting collectSlots;
  setting: private final NumberSetting orderCheck;
  setting: id + "item", new StringSetting("Item", slot == 1 ? "barrel" : "").hint("e.g. barrel or diamond_chestplate").itemPicker()
  setting: this.minPrices[i] = this.addSetting(id + "min-price", new StringSetting("Min Price (each)", slot == 1 ? "3k" : "1k").hint("e.g. 3k"));
  setting: this.enchants[i] = this.addSetting(id + "enchants", new StringSetting("Enchantments", "").enchantsFor(this.items[i]));
  setting: this.restock[i] = this.addSetting(id + "restock", new BooleanSetting("Restock With Orders", false));
  setting: this.orderAmounts[i] = this.addSetting(id + "order-amount", new StringSetting("Order Amount", "64").hint("e.g. 64"));
  setting: this.priceModes[i] = this.addSetting(id + "order-price", new ModeSetting("Order Price", "Beat Top Order", "Beat Top Order", "Fixed"));
  setting: this.fixedPrices[i] = this.addSetting(id + "fixed-price", new StringSetting("Fixed Order Price (each)", "100").hint("e.g. 150k"));
  setting: this.bidIncrements[i] = this.addSetting(id + "bid-increment", new StringSetting("Beat By", "1").hint("e.g. 1 or 100"));
  setting: this.maxPrices[i] = this.addSetting(id + "max-price", new StringSetting("Max Order Price (each)", "").hint("Empty = no limit"));
  setting: this.undercut = this.addSetting("undercut", new StringSetting("Undercut By", "100").hint("e.g. 100"));
  setting: this.priceCheck = this.addSetting("price-check", new NumberSetting("Price Check (s)", 120.0F, 10.0F, 600.0F).step(10.0F));
  setting: this.salesCheck = this.addSetting("sales-check", new NumberSetting("Sales Check (s)", 20.0F, 5.0F, 300.0F).step(5.0F));
  setting: this.perListing = this.addSetting("per-listing", new NumberSetting("Items Per Listing", 1.0F, 1.0F, 64.0F).step(1.0F));
  setting: this.maxListings = this.addSetting("max-listings", new NumberSetting("Max Listings", 25.0F, 1.0F, 50.0F).step(1.0F));
  setting: this.listingDelay = this.addSetting("listing-delay", new NumberSetting("Listing Delay (s)", 0.0F, 0.0F, 5.0F).step(0.25F));
  setting: this.relistGap = this.addSetting("relist-gap", new NumberSetting("Relist Higher At (x undercut)", 3.0F, 1.0F, 20.0F).step(0.5F));
  setting: this.ignoreDrops = this.addSetting("ignore-drops", new NumberSetting("Ignore Drops Over (x undercut)", 20.0F, 1.0F, 100.0F).step(1.0F));
  setting: this.collectSlots = this.addSetting("collect-slots", new NumberSetting("Collect Up To (slots)", 18.0F, 1.0F, 36.0F).step(1.0F));
  setting: this.orderCheck = this.addSetting("order-check", new NumberSetting("Order Check (s)", 15.0F, 5.0F, 300.0F).step(5.0F));
- hooks: onDisable, onEnable, onPacket

## docs/porting/anubis/OrderDropperModule.java (8908 bytes, 236 lines)
- class: OrderDropperModule extends ClientModule
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting orderSlot = this.addSetting("order-slot", new NumberSetting("Order Slot (0 = first)", 0.0F, 0.0F, 44.0F).step(1.0F));
  setting: private final NumberSetting pages = this.addSetting("pages", new NumberSetting("Pages To Drop", 1.0F, 1.0F, 100.0F).step(1.0F));
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Drop Delay (s)", 0.5F, 0.25F, 5.0F).step(0.25F));
- hooks: onDisable, onEnable

## docs/porting/anubis/OrderRestock.java (17922 bytes, 482 lines)
- class: OrderRestock extends -

## docs/porting/anubis/OrdersNav.java (2754 bytes, 81 lines)
- class: OrdersNav extends -

## docs/porting/anubis/OverlayArt.java (8450 bytes, 238 lines)
- class: OverlayArt extends -

## docs/porting/anubis/OverlayWindow.java (9514 bytes, 260 lines)
- class: OverlayWindow extends -

## docs/porting/anubis/PacketMode.java (2409 bytes, 63 lines)
- class: PacketMode extends ElytraFlightMode
- hooks: onDeactivate, onPacketSend, onPlayerMove, onTick

## docs/porting/anubis/PanicPayModule.java (21545 bytes, 573 lines)
- class: PanicPayModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final StringSetting payTo = this.addSetting("pay-to", new StringSetting("Pay To", "").hint("Player name"));
  setting: private final BooleanSetting sellArmor = this.addSetting("sell-armor", new BooleanSetting("Sell Armor", true));
  setting: private final BooleanSetting sellOffhand = this.addSetting("sell-offhand", new BooleanSetting("Sell Offhand", true));
- hooks: onDisable, onEnable, onPacket

## docs/porting/anubis/PearlFlight.java (9869 bytes, 259 lines)
- class: PearlFlight extends -

## docs/porting/anubis/PearlTrajectoryModule.java (16342 bytes, 360 lines)
- class: PearlTrajectoryModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting sPredict = this.addSetting("predict", new BooleanSetting("Predict", true));
  setting: private final BooleanSetting sTrail = this.addSetting("trail", new BooleanSetting("Trail", true));
  setting: private final BooleanSetting sOthers = this.addSetting("others-pearls", new BooleanSetting("Others' Pearls", false));
  setting: private final ModeSetting sLanding = this.addSetting("landing", new ModeSetting("Landing", "Ring", "Ring", "Box", "None"));
  setting: private final BooleanSetting sInfo = this.addSetting("landing-info", new BooleanSetting("Landing Info", true));
  setting: private final BooleanSetting sGlow = this.addSetting("glow", new BooleanSetting("Glow", true));
  setting: private final BooleanSetting sGradient = this.addSetting("gradient", new BooleanSetting("Gradient", true));
  setting: private final ColorSetting sColor = this.addSetting("color", new ColorSetting("Color", -9524994));
  setting: private final ColorSetting sEndColor = this.addSetting("end-color", new ColorSetting("End Color", -3697942));
  setting: private final ColorSetting sHitColor = this.addSetting("hit-color", new ColorSetting("Hit Color", -42406));
  setting: private final NumberSetting sLineWidth = this.addSetting("line-width", new NumberSetting("Line Width", 2.0F, 0.5F, 5.0F).step(0.5F));
- hooks: onDisable, onRender3D, onTick, renderHudOverlay

## docs/porting/anubis/PeepArt.java (28450 bytes, 745 lines)
- class: PeepArt extends -

## docs/porting/anubis/PeepEffects.java (52693 bytes, 1127 lines)
- class: PeepEffects extends -

## docs/porting/anubis/PeepSky.java (48808 bytes, 1169 lines)
- class: PeepSky extends -

## docs/porting/anubis/PeepSong.java (2269 bytes, 64 lines)

## docs/porting/anubis/PeepWorld.java (2487 bytes, 71 lines)
- class: PeepWorld extends -

## docs/porting/anubis/PerformanceModule.java (4138 bytes, 103 lines)
- class: PerformanceModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting optimize = this.addSetting("optimize-client", new BooleanSetting("Optimize Client", true));
  setting: private final BooleanSetting showStats = this.addSetting("show-stats", new BooleanSetting("Show Stats", true));
  setting: private final BooleanSetting frustumCulling = this.addSetting("frustum-culling", new BooleanSetting("Frustum Culling", true));
  setting: private final NumberSetting scanBudget = this.addSetting("scan-budget-ms", new NumberSetting("Scan Budget ms", 2.0F, 0.5F, 8.0F).step(0.5F));
- hooks: onDisable, onEnable, renderHudOverlay

## docs/porting/anubis/PharaohHeaddressLayer.java (2778 bytes, 57 lines)
- class: PharaohHeaddressLayer extends RenderLayer

## docs/porting/anubis/PharaohHeaddressModule.java (5237 bytes, 142 lines)
- class: PharaohHeaddressModule extends HeadCosmeticModule
- super-name: 'pharaoh-headdress' args-tail: , "Pharaoh Headdress", "Puts a pharaoh headdress on your player model."
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting style = this.addSetting("style", new ModeSetting("Style", "Nemes", "Nemes", "Khepresh", "Sun Disc"));
  setting: private final NumberSetting stripes = this.addSetting("stripes", new NumberSetting("Stripes", 5.0F, 3.0F, 9.0F).step(1.0F));
  setting: private final BooleanSetting collar = this.addSetting("collar", new BooleanSetting("Broad Collar", true));
  setting: private final NumberSetting size = this.addSetting("size", new NumberSetting("Size", 1.0F, 0.8F, 1.3F).step(0.05F));
  setting: private final ModeSetting color = this.addSetting("color", new ModeSetting("Color", "Theme", "Theme", "Manual"));
  setting: private final ColorSetting gold = this.addSetting("manual-gold", new ColorSetting("Gold Color", -7688204));
  setting: private final ColorSetting inlay = this.addSetting("manual-inlay", new ColorSetting("Inlay Color", -13738055));
  setting: private final ColorSetting gem = this.addSetting("manual-gem", new ColorSetting("Gem Color", -10313473));
  setting: private final BooleanSetting gemGlow = this.addSetting("gem-glow", new BooleanSetting("Gem Glow", true));
  setting: private final BooleanSetting glint = this.addSetting("glint", new BooleanSetting("Glint", true));
  setting: private final BooleanSetting friends = this.addSetting("friends", new BooleanSetting("On Friends", false));

## docs/porting/anubis/PharaohMesh.java (27352 bytes, 728 lines)
- class: PharaohMesh extends -

## docs/porting/anubis/PinkWater.java (24751 bytes, 676 lines)
- class: PinkWater extends -

## docs/porting/anubis/Pitch40Mode.java (3310 bytes, 103 lines)
- class: Pitch40Mode extends ElytraFlightMode
- hooks: onActivate, onTick

## docs/porting/anubis/PlayerBypassAutoRtp.java (35518 bytes, 843 lines)
- class: PlayerBypassAutoRtp extends -
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final BooleanSetting enabled;
  setting: private final StringSetting command;
  setting: private final NumberSetting scanTime;
  setting: private final NumberSetting delay;
  setting: private final NumberSetting timeout;
  setting: private final NumberSetting maxRtps;
  setting: private final BooleanSetting stopOnSuspect;
  setting: private final StringSetting menuItem;
  setting: private final BooleanSetting sound;
  setting: private final BooleanSetting showCoordinates;
  setting: BooleanSetting enabled,
  setting: StringSetting command,
  setting: NumberSetting scanTime,
  setting: NumberSetting delay,
  setting: NumberSetting timeout,
  setting: NumberSetting maxRtps,
  setting: BooleanSetting stopOnSuspect,
  setting: StringSetting menuItem,
  setting: BooleanSetting sound,
  setting: BooleanSetting showCoordinates
  setting: private static long millis(NumberSetting setting) {
- hooks: onAttack, onInteraction

## docs/porting/anubis/PlayerBypassModule.java (23093 bytes, 536 lines)
- class: PlayerBypassModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final NumberSetting opacity = this.addSetting("opacity", new NumberSetting("Opacity", 140.0F, 10.0F, 255.0F).step(1.0F));
  setting: private final BooleanSetting tracers = this.addSetting("tracers", new BooleanSetting("Tracers", false));
  setting: private final NumberSetting sensitivity = this.addSetting("sens", new NumberSetting("Sensitivity", 5.0F, 1.0F, 10.0F).step(1.0F));
  setting: private final BooleanSetting sound = this.addSetting("sound", new BooleanSetting("Sound", true));
  setting: private final BooleanSetting showCoordinates = this.addSetting("show-coordinates", new BooleanSetting("Show Coordinates", true));
  setting: private final BooleanSetting disconnect = this.addSetting("disconnect-on-spotted", new BooleanSetting("Auto Disconnect", false));
  setting: private final BooleanSetting autoRtp = this.addSetting("auto-rtp", new BooleanSetting("Auto RTP", false));
  setting: private final StringSetting rtpCommand = this.addSetting("rtp-command", new StringSetting("RTP Command", "rtp").hint("Without the slash, e.g. rtp"));
  setting: private final NumberSetting rtpScanTime = this.addSetting("rtp-scan-time", new NumberSetting("Scan Time (s)", 5.0F, 2.0F, 30.0F).step(0.5F));
  setting: private final NumberSetting rtpDelay = this.addSetting("rtp-delay", new NumberSetting("RTP Delay (s)", 6.0F, 3.0F, 120.0F).step(0.5F));
  setting: private final NumberSetting rtpTimeout = this.addSetting("rtp-max-timeout", new NumberSetting("RTP Timeout (s)", 10.0F, 3.0F, 60.0F).step(1.0F));
  setting: private final NumberSetting rtpMax = this.addSetting("rtp-max", new NumberSetting("Max RTPs (0 = unlimited)", 100.0F, 0.0F, 500.0F).step(1.0F));
  setting: private final BooleanSetting rtpStopOnSuspect = this.addSetting("rtp-stop-on-suspect", new BooleanSetting("Stop On Suspect", false));
  setting: private final StringSetting rtpMenuItem = this.addSetting(
  setting: "rtp-menu-item", new StringSetting("Menu Item", "").hint("Clicked if the command opens a menu, e.g. overworld")
  setting: BooleanSetting notifications = this.usesNotifications();
- hooks: onDisable, onEnable, onRender3D

## docs/porting/anubis/PlayerDetectionModule.java (16463 bytes, 392 lines)
- class: PlayerDetectionModule extends ClientModule
- super-name: 'player-detection' args-tail: , "Player Detection", "Detects when players are in the world.", ModuleCategory.DONUT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final StringSetting modulesToToggle = this.addSetting("modules-to-toggle", new StringSetting("Modules To Toggle", ""));
  setting: private final BooleanSetting enableDisconnect = this.addSetting("disconnect", new BooleanSetting("Disconnect", true));
  setting: private final ModeSetting notificationMode = this.addSetting("notification-mode", new ModeSetting("Notification Mode", "Both", "Chat", "Toast", "Both"));
  setting: private final BooleanSetting toggleOnPlayer = this.addSetting("toggle-on-detect", new BooleanSetting("Toggle On Detect", true));
  setting: private final StringSetting userWhitelist = this.addSetting("user-whitelist", new StringSetting("User Whitelist", ""));
  setting: private final BooleanSetting enableWebhook = this.addSetting("webhook", new BooleanSetting("Webhook", false));
  setting: private final StringSetting webhookUrl = this.addSetting("webhook-url", new StringSetting("Webhook URL", ""));
  setting: private final BooleanSetting selfPing = this.addSetting("self-ping", new BooleanSetting("Self Ping", false));
  setting: private final StringSetting discordId = this.addSetting("discord-id", new StringSetting("Discord ID", ""));
  setting: private final BooleanSetting enablePanicPay = this.addSetting("enable-panic-pay", new BooleanSetting("Enable Panic Pay", false));
  setting: private final StringSetting panicPayTarget = this.addSetting("target-player", new StringSetting("Target Player", ""));
  setting: private final StringSetting panicPayAmount = this.addSetting("amount", new StringSetting("Amount", ""));
- hooks: onDisable, onEnable

## docs/porting/anubis/Product.java (6088 bytes, 195 lines)

## docs/porting/anubis/ProtectedText.java (7536 bytes, 211 lines)
- class: ProtectedText extends -

## docs/porting/anubis/RadarModule.java (1898 bytes, 54 lines)
- class: RadarModule extends ClientModule
- super-name: 'radar' args-tail: , "Radar", "A round radar of the players around you.", ModuleCategory.CLIENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting range = this.addSetting("range", new NumberSetting("Range", 48.0F, 8.0F, 256.0F).step(1.0F));
  setting: private final NumberSetting size = this.addSetting("size", new NumberSetting("Size", 150.0F, 80.0F, 320.0F).step(1.0F));
  setting: private final BooleanSetting rotate = this.addSetting("rotate", new BooleanSetting("Rotate", true));
  setting: private final ColorSetting dotColor = this.addSetting("dot-color", new ColorSetting("Player Color", -47814));

## docs/porting/anubis/RegionMapModule.java (2505 bytes, 63 lines)
- class: RegionMapModule extends ClientModule
- super-name: 'region-map' args-tail: , "Region Map", "DonutSMP goliath map with directional indicator.", ModuleCategory.CLIENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting squareSize = this.addSetting("square-size", new NumberSetting("Cell Size", 6.0F, 3.0F, 16.0F).step(0.5F));
  setting: private final NumberSetting playerScale = this.addSetting("player-scale", new NumberSetting("Player Scale", 1.0F, 0.5F, 3.0F).step(0.1F));
  setting: private final NumberSetting textScale = this.addSetting("text-scale", new NumberSetting("Text Scale", 1.0F, 0.1F, 2.0F).step(0.1F));
  setting: private final NumberSetting opacity = this.addSetting("opacity", new NumberSetting("Opacity", 1.0F, 0.1F, 1.0F).step(0.05F));
  setting: private final BooleanSetting shadow = this.addSetting("shadow", new BooleanSetting("Shadow", true));
  setting: private final BooleanSetting showRegionIds = this.addSetting("show-region-ids", new BooleanSetting("Show Goliath Numbers", true));
  setting: private final BooleanSetting showLegend = this.addSetting("show-legend", new BooleanSetting("Show Legend", true));
  setting: private final BooleanSetting showCoordinates = this.addSetting("show-coordinates", new BooleanSetting("Show Coordinates", true));
  setting: private final ColorSetting playerIndicatorColor = this.addSetting(new ColorSetting("Player Indicator", -52686));
  setting: public ColorSetting playerIndicatorColor() {

## docs/porting/anubis/RelicParticlesModule.java (15849 bytes, 362 lines)
- class: RelicParticlesModule extends ClientModule
- super-name: 'particles' args-tail: , "Particles", "Egyptian particles for totem pops, projectiles and footsteps.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting pops = this.addSetting("pops", new BooleanSetting("Totem Pops", true));
  setting: private final ModeSetting popGlyph = this.addSetting("pop-glyph", new ModeSetting("Pop Glyph", "Mixed", "Mixed", "Ankh", "Scarab", "Sand", "Spark"));
  setting: private final NumberSetting popBurst = this.addSetting("pop-burst", new NumberSetting("Pop Burst", 26.0F, 4.0F, 80.0F).step(1.0F));
  setting: private final BooleanSetting ownPops = this.addSetting("own-pops", new BooleanSetting("Own Pops", true));
  setting: private final BooleanSetting projectiles = this.addSetting("projectiles", new BooleanSetting("Projectiles", true));
  setting: private final BooleanSetting pearls = this.addSetting("pearls", new BooleanSetting("Pearls", true));
  setting: private final BooleanSetting arrows = this.addSetting("arrows", new BooleanSetting("Arrows", true));
  setting: private final BooleanSetting tridents = this.addSetting("tridents", new BooleanSetting("Tridents", true));
  setting: private final ModeSetting trailGlyph = this.addSetting("trail-glyph", new ModeSetting("Trail Glyph", "Spark", "Spark", "Sand", "Ankh", "Scarab", "Mixed"));
  setting: private final NumberSetting trailDensity = this.addSetting("trail-density", new NumberSetting("Trail Density", 2.0F, 1.0F, 6.0F).step(1.0F));
  setting: private final BooleanSetting footsteps = this.addSetting("footsteps", new BooleanSetting("Footsteps", false));
  setting: private final ModeSetting stepGlyph = this.addSetting("step-glyph", new ModeSetting("Step Glyph", "Sand", "Sand", "Spark", "Ankh", "Scarab", "Mixed"));
  setting: private final NumberSetting stepDensity = this.addSetting("step-density", new NumberSetting("Step Density", 2.0F, 1.0F, 6.0F).step(1.0F));
  setting: private final NumberSetting size = this.addSetting("size", new NumberSetting("Size", 1.0F, 0.3F, 2.5F).step(0.05F));
  setting: private final NumberSetting lifetime = this.addSetting("lifetime", new NumberSetting("Lifetime", 1.4F, 0.3F, 4.0F).step(0.1F));
  setting: private final NumberSetting limit = this.addSetting("limit", new NumberSetting("Limit", 240.0F, 40.0F, CAPACITY).step(10.0F));
  setting: private final BooleanSetting halo = this.addSetting("halo", new BooleanSetting("Halo", true));
  setting: private final ModeSetting colorMode = this.addSetting("color-mode", new ModeSetting("Color", "Theme", "Theme", "Manual"));
  setting: private final ColorSetting mainColor = this.addSetting("main-color", new ColorSetting("Main Color", -12548362));
  setting: private final ColorSetting secondColor = this.addSetting("second-color", new ColorSetting("Second Color", -14992226));
- hooks: onDisable, onEnable

## docs/porting/anubis/RivalBook.java (9217 bytes, 281 lines)
- class: RivalBook extends -

## docs/porting/anubis/SellRoutine.java (12256 bytes, 360 lines)
- class: SellRoutine extends -

## docs/porting/anubis/ServerText.java (9775 bytes, 312 lines)
- class: ServerText extends -

## docs/porting/anubis/Setting.java (6054 bytes, 215 lines)
- class: Setting extends -

## docs/porting/anubis/ShaderEspModule.java (13188 bytes, 304 lines)
- class: ShaderEspModule extends ClientModule
- super-name: 'glow-esp' args-tail: , "Glow ESP", "Outlines entities through walls with a glow.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting players = this.addSetting("players", new BooleanSetting("Players", true));
  setting: private final BooleanSetting passives = this.addSetting("passives", new BooleanSetting("Passives", false));
  setting: private final BooleanSetting items = this.addSetting("items", new BooleanSetting("Items", false));
  setting: private final BooleanSetting crystals = this.addSetting("crystals", new BooleanSetting("Crystals", true));
  setting: private final BooleanSetting markTarget = this.addSetting("mark-target", new BooleanSetting("Mark Target", true));
  setting: private final ModeSetting colorMode = this.addSetting("color", new ModeSetting("Color", "Theme", "Theme", "Manual"));
  setting: private final ColorSetting playerColor = this.addSetting("player-color", new ColorSetting("Player Color", -13338378));
  setting: private final ColorSetting friendColor = this.addSetting("friend-color", new ColorSetting("Friend Color", -7358982));
  setting: private final ColorSetting passiveColor = this.addSetting("passive-color", new ColorSetting("Passive Color", -13061400));
  setting: private final ColorSetting itemColor = this.addSetting("item-color", new ColorSetting("Item Color", -11744808));
  setting: private final ColorSetting crystalColor = this.addSetting("crystal-color", new ColorSetting("Crystal Color", -6128394));
  setting: private final ColorSetting targetColor = this.addSetting("target-color", new ColorSetting("Target Color", -2693891));
  setting: private final NumberSetting stroke = this.addSetting("stroke", new NumberSetting("Stroke", 2.0F, 0.5F, 6.0F).step(0.5F));
  setting: private final NumberSetting aura = this.addSetting("aura", new NumberSetting("Aura", 55.0F, 0.0F, 100.0F).step(5.0F));
  setting: private final NumberSetting auraReach = this.addSetting("aura-reach", new NumberSetting("Aura Reach", 10.0F, 3.0F, 24.0F).step(1.0F));
  setting: private final NumberSetting fill = this.addSetting("fill", new NumberSetting("Fill", 10.0F, 0.0F, 60.0F).step(5.0F));
  setting: private final NumberSetting sheen = this.addSetting("sheen", new NumberSetting("Sheen", 30.0F, 0.0F, 100.0F).step(5.0F));
  setting: private final ColorSetting sheenColor = this.addSetting("sheen-color", new ColorSetting("Sheen Color", -2299649));
  setting: private final BooleanSetting breathe = this.addSetting("breathe", new BooleanSetting("Breathe", false));
  setting: private final NumberSetting distance = this.addSetting("distance", new NumberSetting("Distance", 64.0F, 8.0F, 192.0F).step(4.0F));
  setting: private final NumberSetting limit = this.addSetting("limit", new NumberSetting("Limit", 48.0F, 4.0F, 96.0F).step(1.0F));
  setting: ColorSetting group;
- hooks: onDisable, onEnable

## docs/porting/anubis/ShaderEspPass.java (14561 bytes, 387 lines)
- class: ShaderEspPass extends -

## docs/porting/anubis/ShieldBreakerModule.java (6061 bytes, 148 lines)
- class: ShieldBreakerModule extends ClientModule
- super-name: 'shield-breaker' args-tail: , "Shield Breaker", "Swaps to an axe for any hit into a raised shield. Auto also makes the hit.", ModuleCategory.COMBAT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "Passive", "Passive", "Auto"));
  setting: private final BooleanSetting switchBack = this.addSetting("switch-back", new BooleanSetting("Switch Back", true));
- hooks: onAutoTick, onDisable, onEnable, onTick

## docs/porting/anubis/ShotView.java (3405 bytes, 101 lines)
- class: ShotView extends -

## docs/porting/anubis/SingleAnchorMacroModule.java (23737 bytes, 584 lines)
- class: SingleAnchorMacroModule extends ClientModule
- super-name: 'anchor-macro' args-tail: , "Anchor Macro", "Places, charges and blows up respawn anchors on right-click.", ModuleCategory.COMBAT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "Single", "Single", "Double"));
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Delay", 0.0F, 0.0F, 5.0F).step(1.0F));
  setting: private final BooleanSetting blastGuard = this.addSetting("safe-anchor", new BooleanSetting("Safe Anchor", true));
  setting: private final ModeSetting withoutGuard = this.addSetting("without-guard", new ModeSetting("If Unguarded", "Detonate", "Detonate", "Cancel"));
  setting: private final BooleanSetting switchBack = this.addSetting("switch-back", new BooleanSetting("Switch Back", false));
  setting: private final BooleanSetting protectLoot = this.addSetting("protect-loot", new BooleanSetting("Protect Loot", true));
- hooks: onDisable, onEnable, onPacketApplied, onTick

## docs/porting/anubis/SkinChangeModule.java (10909 bytes, 274 lines)
- class: SkinChangeModule extends ClientModule
- super-name: 'skin-change' args-tail: , "Skin Change", "Wear any player's skin client-side.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final StringSetting selfPlayerSetting = this.addSetting("self-player", new StringSetting("Self Player", ""));
  setting: private final StringSetting othersPlayerSetting = this.addSetting("others-player", new StringSetting("Others Player", ""));
- hooks: onDisable, onEnable

## docs/porting/anubis/SkyCanvas.java (12167 bytes, 296 lines)
- class: SkyCanvas extends -

## docs/porting/anubis/SkyEmoji.java (29901 bytes, 705 lines)

## docs/porting/anubis/SkyImage.java (261 bytes, 15 lines)

## docs/porting/anubis/SkyLyrics.java (28851 bytes, 698 lines)
- class: SkyLyrics extends -

## docs/porting/anubis/SkyMesh.java (5385 bytes, 139 lines)
- class: SkyMesh extends -

## docs/porting/anubis/SkyMips.java (2572 bytes, 82 lines)
- class: SkyMips extends -

## docs/porting/anubis/SkyPaint.java (791 bytes, 23 lines)

## docs/porting/anubis/SkyTexture.java (4388 bytes, 132 lines)
- class: SkyTexture extends -

## docs/porting/anubis/SlashTrail.java (5895 bytes, 149 lines)
- class: SlashTrail extends -

## docs/porting/anubis/SlotReturn.java (2302 bytes, 74 lines)
- class: SlotReturn extends -
- hooks: tick

## docs/porting/anubis/SlowSwingModule.java (862 bytes, 27 lines)
- class: SlowSwingModule extends ClientModule
- super-name: 'slow-swing' args-tail: , "Slow Swing", "Control hand swing animation speed.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting speed = this.addSetting("speed", new NumberSetting("Speed", 0.25F, 0.1F, 2.0F).step(0.05F));

## docs/porting/anubis/SneakModule.java (1268 bytes, 43 lines)
- class: SneakModule extends ClientModule
- super-name: 'sneak' args-tail: , "Sneak", "Sneaks for you.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "Vanilla", "Packet", "Vanilla"));
- hooks: onDisable, onEnable

## docs/porting/anubis/SnipeTarget.java (9317 bytes, 290 lines)
- class: SnipeTarget extends -
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: static List<StringSetting.Preset> choices() {
  setting: List<StringSetting.Preset> out = new ArrayList<>();
  setting: out.add(new StringSetting.Preset(preset.value, preset.label, BuiltInRegistries.ITEM.getKey(preset.item).getPath(), true));

## docs/porting/anubis/SniperBot.java (51173 bytes, 1342 lines)
- class: SniperBot extends -

## docs/porting/anubis/SpamModule.java (7408 bytes, 179 lines)
- class: SpamModule extends ClientModule
- super-name: 'spam' args-tail: , "Spam", "Spams specified messages in chat.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final StringListSetting messages = this.addSetting("messages", new StringListSetting("Messages", "Anubis was here!"));
  setting: private final NumberSetting delay = this.addSetting("delay", new NumberSetting("Delay", 20.0F, 0.0F, 1200.0F).step(1.0F));
  setting: private final BooleanSetting disableOnLeave = this.addSetting("disable-on-leave", new BooleanSetting("Disable On Leave", true));
  setting: private final BooleanSetting disableOnDisconnect = this.addSetting("disable-on-disconnect", new BooleanSetting("Disable On Disconnect", true));
  setting: private final BooleanSetting random = this.addSetting("randomise", new BooleanSetting("Randomise", false));
  setting: private final BooleanSetting autoSplitMessages = this.addSetting("auto-split-messages", new BooleanSetting("Auto Split Messages", false));
  setting: private final NumberSetting splitLength = this.addSetting("split-length", new NumberSetting("Split Length", 256.0F, 1.0F, 256.0F).step(1.0F));
  setting: private final NumberSetting autoSplitDelay = this.addSetting("split-delay", new NumberSetting("Split Delay", 20.0F, 0.0F, 200.0F).step(1.0F));
  setting: private final BooleanSetting bypass = this.addSetting("bypass", new BooleanSetting("Bypass", false));
  setting: private final BooleanSetting uppercase = this.addSetting("include-uppercase-characters", new BooleanSetting("Include Uppercase Characters", true));
  setting: private final NumberSetting length = this.addSetting("length", new NumberSetting("Length", 16.0F, 1.0F, 256.0F).step(1.0F));
- hooks: onDisable, onEnable

## docs/porting/anubis/SpawnerAlerts.java (5695 bytes, 147 lines)
- class: SpawnerAlerts extends -

## docs/porting/anubis/SpawnerNametagsModule.java (9256 bytes, 230 lines)
- class: SpawnerNametagsModule extends ClientModule
- super-name: 'spawner-nametags' args-tail: , "Spawner Nametags", "Shows each spawner's mob and activation range over the block.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting sRange = this.addSetting("range", new NumberSetting("Range", 64.0F, 8.0F, 256.0F).step(1.0F));
  setting: private final BooleanSetting sRadius = this.addSetting("activation-radius", new BooleanSetting("Activation Radius", true));
- hooks: onDisable, onEnable, onRender3D, renderHudOverlay

## docs/porting/anubis/SpawnerNotifierModule.java (4816 bytes, 132 lines)
- class: SpawnerNotifierModule extends ClientModule
- super-name: 'spawner-notifier' args-tail: , "Spawner Notifier", "Scans chunks for mob spawners and highlights them.", ModuleCategory.DONUT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: private final BooleanSetting sSound = this.addSetting("sound", new BooleanSetting("Sound", true));
  setting: private final BooleanSetting sRender = this.addSetting("render", new BooleanSetting("Render", true));
  setting: private final ColorSetting sColor = this.addSetting("color", new ColorSetting("Color", -587246251));
- hooks: onDisable, onEnable, onRender3D

## docs/porting/anubis/SpawnerProtectModule.java (32114 bytes, 764 lines)
- class: SpawnerProtectModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final NumberSetting targetStackCount = this.addSetting("stack-to-deposit", new NumberSetting("Stack To Deposit", 35.0F, 1.0F, 35.0F).step(1.0F));
  setting: private final NumberSetting scanRange = this.addSetting("trigger-range", new NumberSetting("Trigger Range", 64.0F, 16.0F, 128.0F).step(0.1F));
  setting: private final NumberSetting rotationSpeed = this.addSetting("rotation-speed", new NumberSetting("Rotation Speed", 15.0F, 1.0F, 30.0F).step(0.1F));
  setting: private final BooleanSetting detectBlockUpdates = this.addSetting("detect-block-updates", new BooleanSetting("Detect Block Updates", true));
  setting: private final StringSetting whitelist = this.addSetting("whitelist", new StringSetting("Whitelist", ""));
  setting: private final NumberSetting breakRange = this.addSetting("break-range", new NumberSetting("Break Range", 5.5F, 1.0F, 8.0F).step(0.1F));
  setting: private final NumberSetting blockUpdateThreshold = this.addSetting(
  setting: "block-update-threshold", new NumberSetting("Block Update Threshold", 5.0F, 1.0F, 20.0F).step(1.0F)
  setting: private final NumberSetting blockUpdateWindow = this.addSetting(
  setting: "block-update-window", new NumberSetting("Block Update Window", 60.0F, 1.0F, 600.0F).step(1.0F)
  setting: private final StringSetting webhookUrl = this.addSetting("webhook-url", new StringSetting("Webhook URL", ""));
- hooks: onDisable, onEnable

## docs/porting/anubis/SpearLungeModule.java (9036 bytes, 222 lines)
- class: SpearLungeModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.KeySetting;
  setting: private final KeySetting key = this.addSetting("lunge-key", new KeySetting("Lunge Key", -1));
  setting: private final BooleanSetting reachPoke = this.addSetting("reach-poke", new BooleanSetting("Reach Poke", false));
  setting: private final BooleanSetting switchBack = this.addSetting("switch-back", new BooleanSetting("Switch Back", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/SpeedMode.java (1925 bytes, 71 lines)
- class: SpeedMode extends -
- hooks: onActivate, onDeactivate, onRubberband, onTick

## docs/porting/anubis/SpeedModule.java (5851 bytes, 139 lines)
- class: SpeedModule extends ClientModule
- super-name: 'speed' args-tail: , "Speed", "Modifies your movement speed when moving on the ground.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "Vanilla", "Strafe", "Vanilla"));
  setting: private final NumberSetting vanillaSpeed = this.addSetting("vanilla-speed", new NumberSetting("Vanilla Speed", 5.6F, 0.0F, 20.0F).step(0.1F));
  setting: private final NumberSetting strafeSpeed = this.addSetting("strafe-speed", new NumberSetting("Strafe Speed", 1.6F, 0.0F, 3.0F).step(0.1F));
  setting: private final BooleanSetting speedLimit = this.addSetting("speed-limit", new BooleanSetting("Speed Limit", false));
  setting: private final NumberSetting timer = this.addSetting("timer", new NumberSetting("Timer", 1.0F, 0.01F, 10.0F).step(0.01F));
  setting: private final BooleanSetting inLiquids = this.addSetting("in-liquids", new BooleanSetting("In Liquids", false));
  setting: private final BooleanSetting whenSneaking = this.addSetting("when-sneaking", new BooleanSetting("When Sneaking", false));
  setting: private final BooleanSetting onlyOnGround = this.addSetting("only-on-ground", new BooleanSetting("Only On Ground", false));
- hooks: onDisable, onEnable

## docs/porting/anubis/SpiderModule.java (1407 bytes, 38 lines)
- class: SpiderModule extends ClientModule
- super-name: 'spider' args-tail: , "Spider", "Allows you to climb walls like a spider.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting climbSpeed = this.addSetting("climb-speed", new NumberSetting("Climb Speed", 0.2F, 0.0F, 10.0F).step(0.1F));
- hooks: onEnable

## docs/porting/anubis/SpotifyHudModule.java (29095 bytes, 705 lines)
- class: SpotifyHudModule extends ClientModule
- super-name: 'spotify-hud' args-tail: , "Spotify HUD", "Shows what Spotify is playing, with synced lyrics and optional media keys.", ModuleCategory.CLIENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.KeySetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting showArtist = this.addSetting("show-artist", new BooleanSetting("Show Artist", true));
  setting: private final BooleanSetting showAlbumArt = this.addSetting("show-album-art", new BooleanSetting("Show Album Art", true));
  setting: private final BooleanSetting showProgress = this.addSetting("show-progress", new BooleanSetting("Show Progress", true));
  setting: private final BooleanSetting scrollTitles = this.addSetting("scroll-titles", new BooleanSetting("Scroll Long Titles", true));
  setting: private final BooleanSetting showLyrics = this.addSetting("show-lyrics", new BooleanSetting("Show Lyrics", true));
  setting: private final ModeSetting lyricLines = this.addSetting("lyric-lines", new ModeSetting("Lyric Lines", "2", "1", "2", "3"));
  setting: private final ModeSetting lyricMotion = this.addSetting("lyric-motion", new ModeSetting("Lyric Motion", "Wave", "Wave", "Glide", "Fade"));
  setting: private final ModeSetting lyricHighlight = this.addSetting("lyric-highlight", new ModeSetting("Lyric Highlight", "Karaoke", "Karaoke", "Line", "Off"));
  setting: private final BooleanSetting lyricsOnline = this.addSetting("lyrics-online", new BooleanSetting("Lyrics Online", true));
  setting: private final BooleanSetting skyLyrics = this.addSetting("sky-lyrics", new BooleanSetting("Sky Lyrics", true));
  setting: private final BooleanSetting skyTitle = this.addSetting("sky-title", new BooleanSetting("Sky Song Title", false));
  setting: private final BooleanSetting skyEmojis = this.addSetting("sky-emojis", new BooleanSetting("Sky Emojis", true));
  setting: private final ModeSetting skyEmojiStyle = this.addSetting(
  setting: "sky-emoji-style", new ModeSetting("Sky Emoji Style", "Behind", "Beside", "Behind", "Replace Word")
  setting: private final BooleanSetting skyFollow = this.addSetting("sky-follow", new BooleanSetting("Sky Follows View", true));
  setting: private final NumberSetting skyHeight = this.addSetting("sky-height", new NumberSetting("Sky Height", 10.0F, 10.0F, 70.0F).step(1.0F));
  setting: private final NumberSetting skySize = this.addSetting("sky-size", new NumberSetting("Sky Text Size", 1.25F, 0.3F, 3.0F).step(0.05F));
  setting: private final NumberSetting skyTitleSize = this.addSetting("sky-title-size", new NumberSetting("Sky Title Size", 1.0F, 0.3F, 3.0F).step(0.05F));
  setting: private final NumberSetting skyEmojiSize = this.addSetting("sky-emoji-size", new NumberSetting("Sky Emoji Size", 1.35F, 0.3F, 3.0F).step(0.05F));
  setting: private final NumberSetting skyOpacity = this.addSetting("sky-opacity", new NumberSetting("Sky Opacity", 0.9F, 0.1F, 1.0F).step(0.05F));
  setting: private final ColorSetting skyTextColor = this.addSetting("sky-text-color", new ColorSetting("Sky Text Color", -1));
  setting: private final ColorSetting skyTitleColor = this.addSetting("sky-title-color", new ColorSetting("Sky Title Color", -1447442));
  setting: private final BooleanSetting skyGlowAtmosphere = this.addSetting("sky-glow-atmosphere", new BooleanSetting("Sky Glow From Atmosphere", true));
  setting: private final ColorSetting skyGlowColor = this.addSetting("sky-glow-color", new ColorSetting("Sky Glow Color", -7713281));
  setting: private final NumberSetting skyGlow = this.addSetting("sky-glow", new NumberSetting("Sky Glow", 0.8F, 0.0F, 1.0F).step(0.05F));
  setting: private final BooleanSetting easterEggs = this.addSetting("easter-eggs", new BooleanSetting("Easter Eggs", true));
  setting: private final ModeSetting pinkWater = this.addSetting("pink-water", new ModeSetting("Pink Water", PinkWater.Design.DEFAULT.label(), PinkWater.modes()));
  setting: private final NumberSetting cardWidth = this.addSetting("card-width", new NumberSetting("Card Width", 320.0F, 200.0F, 560.0F).step(1.0F));
  setting: private final ColorSetting titleColor = this.addSetting("title-color", new ColorSetting("Title Color", -1447442));
  setting: private final ColorSetting artistColor = this.addSetting("artist-color", new ColorSetting("Artist Color", -6052949));
  setting: private final ColorSetting lyricsColor = this.addSetting("lyrics-color", new ColorSetting("Lyrics Color", -657929));
  setting: private final ColorSetting upcomingLyricsColor = this.addSetting("upcoming-lyrics-color", new ColorSetting("Upcoming Lyrics Color", -6052949));
  setting: private final ColorSetting highlightColor = this.addSetting("highlight-color", new ColorSetting("Highlight Color", -14756000));
  setting: private final BooleanSetting showWhenIdle = this.addSetting("show-when-idle", new BooleanSetting("Show When Idle", false));
  setting: private final BooleanSetting mediaKeys = this.addSetting("media-keys", new BooleanSetting("Media Keys", false));
  setting: private final KeySetting playPauseKey = this.addSetting("play-pause-key", new KeySetting("Play / Pause", -1));
  setting: private final KeySetting nextKey = this.addSetting("next-key", new KeySetting("Next Track", -1));
  setting: private final KeySetting previousKey = this.addSetting("previous-key", new KeySetting("Previous Track", -1));
  setting: private final KeySetting[] keys = new KeySetting[]{this.playPauseKey, this.nextKey, this.previousKey};
- hooks: onDisable, onEnable

## docs/porting/anubis/SprintModule.java (748 bytes, 30 lines)
- class: SprintModule extends ClientModule
- super-name: 'sprint' args-tail: , "Sprint", "Keeps you sprinting while you move forward, like vanilla Toggle Sprint.", ModuleCategory.MOVEMENT
- hooks: onDisable, onEnable

## docs/porting/anubis/StableId.java (1849 bytes, 69 lines)
- class: StableId extends -

## docs/porting/anubis/StaffListModule.java (29723 bytes, 790 lines)
- class: StaffListModule extends ClientModule
- super-name: 'staff-list' args-tail: , "Staff List", "Lists online DonutSMP staff.", ModuleCategory.DONUT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: private final BooleanSetting regionAlert = this.addSetting("server-alert", new BooleanSetting("Region Alert", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/StaffLiveModule.java (15978 bytes, 374 lines)
- class: StaffLiveModule extends ClientModule
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: "channels", new StringListSetting("Channels", "yt:wizoxlol", "yt:pastagamer08", "tt:pastagamer08", "tt:theauzzi", "tt:u_vv7_", "yt:DrDonutt")
  setting: private final NumberSetting interval = this.addSetting("check-every", new NumberSetting("Check Every (s)", 60.0F, 15.0F, 600.0F).step(5.0F));
  setting: private final NumberSetting scale = this.addSetting("scale", new NumberSetting("Scale", 1.0F, 0.5F, 3.0F).step(0.05F));
  setting: private final NumberSetting opacity = this.addSetting("opacity", HudPanel.opacitySetting());
- hooks: onDisable, onEnable, renderHudOverlay

## docs/porting/anubis/StandPicker.java (4991 bytes, 135 lines)
- class: StandPicker extends -

## docs/porting/anubis/StorageEspModule.java (15029 bytes, 348 lines)
- class: StorageEspModule extends ClientModule
- super-name: 'storage-esp' args-tail: , "Storage ESP Bypass", "Highlights storage blocks and spawners with per-type colours.", ModuleCategory.BASE_RAID
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: private final BooleanSetting sTracers = this.addSetting("tracers", new BooleanSetting("Tracers", false));
  setting: final BooleanSetting enabled;
  setting: final BooleanSetting tracers;
  setting: final ColorSetting color;
  setting: final ColorSetting tracerColor;
  setting: this.enabled = StorageEspModule.this.addSetting(idOn, new BooleanSetting(label, on));
  setting: this.color = StorageEspModule.this.addSetting(idColor, new ColorSetting(label + " Color", argb));
  setting: this.tracers = StorageEspModule.this.addSetting(idTracers, new BooleanSetting(label + " Tracers", false));
  setting: this.tracerColor = StorageEspModule.this.addSetting(idTracerColor, new ColorSetting(label + " Tracer Color", argb));
- hooks: onDisable, onEnable, onPacketApplied, onPacketReceiveNetty, onRender3D

## docs/porting/anubis/StrafeSpeedMode.java (3195 bytes, 92 lines)
- class: StrafeSpeedMode extends SpeedMode
- hooks: onTick

## docs/porting/anubis/StreamOverlay.java (37603 bytes, 1038 lines)
- class: StreamOverlay extends -

## docs/porting/anubis/StringListSetting.java (4839 bytes, 187 lines)
- class: StringListSetting extends Setting

## docs/porting/anubis/StringSetting.java (2506 bytes, 103 lines)
- class: StringSetting extends Setting
  setting: public final class StringSetting extends Setting {
  setting: private List<StringSetting.Preset> presets = List.of();
  setting: private StringSetting enchantItem;
  setting: private StringSetting enchantSetting;
  setting: public StringSetting(String name, String defaultValue) {
  setting: public StringSetting hint(String hint) {
  setting: public StringSetting itemPicker() {
  setting: public StringSetting presets(List<StringSetting.Preset> presets) {
  setting: public List<StringSetting.Preset> presets() {
  setting: public StringSetting enchantsFor(StringSetting item) {
  setting: public StringSetting enchantItem() {
  setting: public StringSetting enchantSetting() {

## docs/porting/anubis/SusChunkFinderModule.java (44696 bytes, 1134 lines)
- class: SusChunkFinderModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting method = this.addSetting("method", new ModeSetting("Method", "Classic", "Classic", "ANBS+ Scan"));
  setting: private final NumberSetting spreadRadius = this.addSetting("spread-radius", new NumberSetting("Simulation Distance", 5.0F, 2.0F, 16.0F).step(1.0F));
  setting: private final NumberSetting sensitivity = this.addSetting("packet-sensitivity", new NumberSetting("Sensitivity", 6.0F, 1.0F, 20.0F).step(1.0F));
  setting: private final BooleanSetting kelp = this.growthSign("growth-kelp", "Kelp");
  setting: private final BooleanSetting caveVines = this.growthSign("growth-cave-vines", "Cave Vines");
  setting: private final BooleanSetting vines = this.growthSign("growth-vines", "Vines");
  setting: private final BooleanSetting bamboo = this.growthSign("growth-bamboo", "Bamboo");
  setting: private final BooleanSetting cocoa = this.growthSign("growth-cocoa", "Cocoa");
  setting: private final BooleanSetting beeNests = this.growthSign("growth-bee-nests", "Bee Nests");
  setting: private final BooleanSetting[] growthSigns = new BooleanSetting[]{null, this.kelp, this.caveVines, this.vines, this.bamboo, this.cocoa, this.beeNests};
  setting: private final ColorSetting chunkColor = this.addSetting("chunk-color", new ColorSetting("Chunk Color", 1627325444));
  setting: private final BooleanSetting tracers = this.addSetting("tracers", new BooleanSetting("Tracers", true));
  setting: private final BooleanSetting detectMined = this.addSetting("detect-mined-clusters", new BooleanSetting("Detect Mined Clusters", false));
  setting: private final ColorSetting minedColor = this.addSetting("mined-color", new ColorSetting("Mined Color", 1621511679));
  setting: for (BooleanSetting sign : this.growthSigns) {
  setting: private BooleanSetting growthSign(String id, String name) {
  setting: return this.addSetting(id, new BooleanSetting(name, true));
- hooks: onBlockUpdate, onDisable, onEnable, onPacketApplied, onRender3D, onTick

## docs/porting/anubis/SwingAnimationModule.java (7035 bytes, 171 lines)
- class: SwingAnimationModule extends ClientModule
- super-name: 'swing-animation' args-tail: , "Swing Animation", "Changes your first-person swing animation.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting style = this.addSetting("style", new ModeSetting("Style", "Slash", "Slash", "Chop", "Hook", "Spin", "Double Tap", "Push"));
  setting: private final NumberSetting tempo = this.addSetting("tempo", new NumberSetting("Tempo", 1.0F, 0.4F, 2.5F).step(0.05F));
  setting: private final NumberSetting intensity = this.addSetting("intensity", new NumberSetting("Intensity", 1.0F, 0.2F, 2.0F).step(0.05F));
  setting: private final BooleanSetting offhand = this.addSetting("offhand", new BooleanSetting("Offhand Too", true));
  setting: private final BooleanSetting combatOnly = this.addSetting("combat-only", new BooleanSetting("Combat Only", false));
- hooks: onDisable, onEnable

## docs/porting/anubis/SwordBotModule.java (15897 bytes, 316 lines)
- class: SwordBotModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting style = this.addSetting("style", new ModeSetting("Style", "Patient", "Patient", "Aggressive"));
  setting: private final NumberSetting range = this.addSetting("range", new NumberSetting("Fight Range", 16.0F, 6.0F, 32.0F).step(1.0F));
  setting: private final NumberSetting turnSpeed = this.addSetting("turn-speed", new NumberSetting("Turn Speed", 1.0F, 0.5F, 1.5F).step(0.05F));
  setting: private final BooleanSetting strafe = this.addSetting("strafe", new BooleanSetting("Strafe", true));
  setting: private final BooleanSetting crits = this.addSetting("crits", new BooleanSetting("Jump Crits", true));
  setting: private final BooleanSetting jumpReset = this.addSetting("jump-reset", new BooleanSetting("Jump Reset", true));
  setting: private final NumberSetting eatBelow = this.addSetting("eat-below", new NumberSetting("Gapple Below HP", 10.0F, 0.0F, 20.0F).step(1.0F));
- hooks: onDisable, onEnable

## docs/porting/anubis/TargetEspModule.java (22109 bytes, 483 lines)
- class: TargetEspModule extends ClientModule
- super-name: 'target-esp' args-tail: , "Target ESP", "Draws an Egyptian mark on your combat target.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting style = this.addSetting("style", new ModeSetting("Style", "Ankh Circle", "Ankh Circle", "Horus Halo", "Sand Vortex", "Capstone"));
  setting: private final ModeSetting colorMode = this.addSetting("color-mode", new ModeSetting("Color", "Theme", "Theme", "Manual"));
  setting: private final ColorSetting mainColor = this.addSetting("main-color", new ColorSetting("Main Color", -12614409));
  setting: private final ColorSetting secondColor = this.addSetting("second-color", new ColorSetting("Second Color", -15189606));
  setting: private final ColorSetting hitColor = this.addSetting("hit-color", new ColorSetting("Hit Color", -2233345));
  setting: private final NumberSetting scale = this.addSetting("scale", new NumberSetting("Scale", 1.0F, 0.6F, 1.8F).step(0.1F));
  setting: private final NumberSetting tempo = this.addSetting("tempo", new NumberSetting("Tempo", 1.0F, 0.3F, 2.4F).step(0.1F));
  setting: private final NumberSetting opacity = this.addSetting("opacity", new NumberSetting("Opacity", 0.9F, 0.2F, 1.0F).step(0.05F));
  setting: private final NumberSetting memory = this.addSetting("memory", new NumberSetting("Memory", 4.0F, 0.5F, 15.0F).step(0.5F));
  setting: private final BooleanSetting crosshair = this.addSetting("crosshair", new BooleanSetting("Crosshair Pick", true));
  setting: private final BooleanSetting playersOnly = this.addSetting("players-only", new BooleanSetting("Players Only", false));
  setting: private final BooleanSetting hurtFlash = this.addSetting("hurt-flash", new BooleanSetting("Hit Flash", true));
  setting: private final BooleanSetting throughWalls = this.addSetting("through-walls", new BooleanSetting("Through Walls", false));
- hooks: onDisable, onEnable

## docs/porting/anubis/TeleportConfirm.java (1826 bytes, 66 lines)
- class: TeleportConfirm extends -

## docs/porting/anubis/TextPanels.java (7760 bytes, 220 lines)
- class: TextPanels extends -

## docs/porting/anubis/TimeChangerModule.java (2835 bytes, 84 lines)
- class: TimeChangerModule extends ClientModule
- super-name: 'time-changer' args-tail: , "Time Changer", "Makes you able to set a custom time.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting time = this.addSetting("time", new NumberSetting("Time", 0.0F, -20000.0F, 20000.0F).step(1.0F));
- hooks: onDisable, onEnable

## docs/porting/anubis/TotemSpiritModule.java (17022 bytes, 404 lines)
- class: TotemSpiritModule extends ClientModule
- super-name: 'totem-spirit' args-tail: , "Totem Spirit", "A glowing ghost rises when a player pops a totem.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting kaTime = this.addSetting("ka-time", new NumberSetting("Ka Time", 2.4F, 0.6F, 6.0F).step(0.1F));
  setting: private final NumberSetting ascent = this.addSetting("ascent", new NumberSetting("Ascent", 1.6F, 0.0F, 4.0F).step(0.1F));
  setting: private final ModeSetting look = this.addSetting("look", new ModeSetting("Look", "Glass", "Glass", "Wire"));
  setting: private final NumberSetting opacity = this.addSetting("opacity", new NumberSetting("Opacity", 0.65F, 0.15F, 1.0F).step(0.05F));
  setting: private final BooleanSetting kaPose = this.addSetting("ka-pose", new BooleanSetting("Ka Pose", true));
  setting: private final BooleanSetting crest = this.addSetting("crest", new BooleanSetting("Ankh Crest", true));
  setting: private final BooleanSetting seal = this.addSetting("seal", new BooleanSetting("Ground Seal", true));
  setting: private final BooleanSetting own = this.addSetting("own", new BooleanSetting("Own Pops", false));
  setting: private final BooleanSetting throughWalls = this.addSetting("through-walls", new BooleanSetting("Through Walls", false));
  setting: private final ModeSetting colorMode = this.addSetting("color-mode", new ModeSetting("Color", "Theme", "Theme", "Manual"));
  setting: private final ColorSetting bodyColor = this.addSetting("body-color", new ColorSetting("Body Color", -11891723));
  setting: private final ColorSetting auraColor = this.addSetting("aura-color", new ColorSetting("Aura Color", -14860125));
- hooks: onDisable, onEnable

## docs/porting/anubis/TpMacroModule.java (4176 bytes, 102 lines)
- class: TpMacroModule extends ClientModule
- super-name: 'tp-macro' args-tail: , "Tp Macro", "Sends /tpa or /tpahere to one player on a timer.", ModuleCategory.DONUT_MACROS
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: import net.anubis.client.module.setting.StringSetting;
  setting: private final ModeSetting command = this.addSetting("command", new ModeSetting("Command", "tpa", "tpa", "tpahere"));
  setting: private final StringSetting target = this.addSetting("player", new StringSetting("Player", "").hint("Player name"));
  setting: private final NumberSetting interval = this.addSetting("interval", new NumberSetting("Interval (s)", 1.0F, 0.25F, 60.0F).step(0.25F));
- hooks: onDisable, onEnable, onPacket, onTick

## docs/porting/anubis/TracersModule.java (13740 bytes, 265 lines)
- class: TracersModule extends ClientModule
- super-name: 'tracers' args-tail: , "Tracers", "Displays tracer lines to specified entities.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting players = this.addSetting("players", new BooleanSetting("Players", true));
  setting: private final BooleanSetting animals = this.addSetting("animals", new BooleanSetting("Animals", false));
  setting: private final BooleanSetting waterAnimals = this.addSetting("water-animals", new BooleanSetting("Water Animals", false));
  setting: private final BooleanSetting monsters = this.addSetting("monsters", new BooleanSetting("Monsters", false));
  setting: private final BooleanSetting ambient = this.addSetting("ambient", new BooleanSetting("Ambient", false));
  setting: private final BooleanSetting misc = this.addSetting("misc", new BooleanSetting("Misc", false));
  setting: private final BooleanSetting ignoreSelf = this.addSetting("ignore-self", new BooleanSetting("Ignore Self", false));
  setting: private final BooleanSetting ignoreFriends = this.addSetting("ignore-friends", new BooleanSetting("Ignore Friends", false));
  setting: private final BooleanSetting showInvisible = this.addSetting("show-invisible", new BooleanSetting("Show Invisible", true));
  setting: private final ModeSetting style = this.addSetting("style", new ModeSetting("Style", "Lines", "Lines", "Offscreen"));
  setting: private final ModeSetting target = this.addSetting("target", new ModeSetting("Target", "Body", "Head", "Body", "Feet"));
  setting: private final BooleanSetting stem = this.addSetting("stem", new BooleanSetting("Stem", true));
  setting: private final NumberSetting maxDistance = this.addSetting("max-distance", new NumberSetting("Max Distance", 256.0F, 0.0F, 256.0F).step(1.0F));
  setting: private final NumberSetting distanceOffscreen = this.addSetting(
  setting: "distance-offscreen", new NumberSetting("Distance Offscreen", 200.0F, 0.0F, 500.0F).step(1.0F)
  setting: private final NumberSetting sizeOffscreen = this.addSetting("size-offscreen", new NumberSetting("Size Offscreen", 10.0F, 2.0F, 50.0F).step(1.0F));
  setting: private final BooleanSetting blinkOffscreen = this.addSetting("blink-offscreen", new BooleanSetting("Blink Offscreen", true));
  setting: private final NumberSetting blinkOffscreenSpeed = this.addSetting(
  setting: "blink-offscreen-speed", new NumberSetting("Blink Offscreen Speed", 4.0F, 1.0F, 15.0F).step(1.0F)
  setting: private final BooleanSetting distanceColors = this.addSetting("distance-colors", new BooleanSetting("Distance Colors", false));
  setting: private final BooleanSetting friendOverride = this.addSetting("show-friend-colors", new BooleanSetting("Show Friend Colors", true));
  setting: private final BooleanSetting teamColors = this.addSetting("team-colors", new BooleanSetting("Team Colors", true));
  setting: private final ColorSetting friendColor = this.addSetting("friend-color", new ColorSetting("Friend Color", -16711756));
  setting: private final ColorSetting playersColor = this.addSetting("players-colors", new ColorSetting("Players Color", 2144193997));
  setting: private final ColorSetting animalsColor = this.addSetting("animals-color", new ColorSetting("Animals Color", 2140274577));
  setting: private final ColorSetting waterAnimalsColor = this.addSetting("water-animals-color", new ColorSetting("Water Animals Color", 2140246527));
  setting: private final ColorSetting monstersColor = this.addSetting("monsters-color", new ColorSetting("Monsters Color", 2147455377));
  setting: private final ColorSetting ambientColor = this.addSetting("ambient-color", new ColorSetting("Ambient Color", 2135640907));
  setting: private final ColorSetting miscColor = this.addSetting("misc-color", new ColorSetting("Misc Color", 2140246417));
  setting: private ColorSetting groupColor(Entity entity) {
- hooks: onRender3D, renderHudOverlay

## docs/porting/anubis/TrajectoriesModule.java (48243 bytes, 1101 lines)
- class: TrajectoriesModule extends ClientModule
- super-name: 'trajectories' args-tail: , "Trajectories", "Shows where your projectiles will land.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final BooleanSetting aimPreview = this.addSetting("aim-preview", new BooleanSetting("Aim Preview", true));
  setting: private final BooleanSetting ghostArc = this.addSetting("ghost-arc", new BooleanSetting("Ghost Arc", true));
  setting: private final BooleanSetting inFlight = this.addSetting("in-flight", new BooleanSetting("In Flight", true));
  setting: private final BooleanSetting othersShots = this.addSetting("others-shots", new BooleanSetting("Others' Shots", true));
  setting: private final NumberSetting range = this.addSetting("range", new NumberSetting("Range", 64.0F, 16.0F, 160.0F).step(8.0F));
  setting: private final BooleanSetting bows = this.addSetting("bows", new BooleanSetting("Bows & Crossbows", true));
  setting: private final BooleanSetting tridents = this.addSetting("tridents", new BooleanSetting("Tridents", true));
  setting: private final BooleanSetting throwables = this.addSetting("throwables", new BooleanSetting("Throwables", true));
  setting: private final BooleanSetting pearls = this.addSetting("pearls", new BooleanSetting("Ender Pearls", true));
  setting: private final ModeSetting pathStyle = this.addSetting("path-style", new ModeSetting("Path", "Beads", "Beads", "Dashes", "Solid"));
  setting: private final BooleanSetting flow = this.addSetting("flow", new BooleanSetting("Flow", true));
  setting: private final ModeSetting colorMode = this.addSetting("color", new ModeSetting("Color", "Theme", "Theme", "Manual"));
  setting: private final ColorSetting pathColor = this.addSetting("path-color", new ColorSetting("Path Color", -13338378));
  setting: private final NumberSetting thickness = this.addSetting("thickness", new NumberSetting("Thickness", 2.25F, 0.5F, 5.0F).step(0.25F));
  setting: private final BooleanSetting halo = this.addSetting("halo", new BooleanSetting("Halo", true));
  setting: private final BooleanSetting throughWalls = this.addSetting("through-walls", new BooleanSetting("Through Walls", true));
  setting: private final ModeSetting marker = this.addSetting("marker", new ModeSetting("Marker", "Ankh", "Ankh", "Sun Disk", "None"));
  setting: private final NumberSetting markerScale = this.addSetting("marker-scale", new NumberSetting("Marker Scale", 1.0F, 0.5F, 2.0F).step(0.1F));
  setting: private final BooleanSetting targetBox = this.addSetting("target-box", new BooleanSetting("Target Box", true));
  setting: private final ColorSetting hitColor = this.addSetting("hit-color", new ColorSetting("Hit Color", -6635270));
  setting: private final BooleanSetting flightTime = this.addSetting("flight-time", new BooleanSetting("Flight Time", true));
  setting: if (id.equals(setting.id()) && setting instanceof BooleanSetting toggle) {
- hooks: onDisable, onEnable, renderHudOverlay

## docs/porting/anubis/TridentBoostModule.java (1344 bytes, 40 lines)
- class: TridentBoostModule extends ClientModule
- super-name: 'trident-boost' args-tail: , "Trident Boost", "Boosts you when using riptide with a trident.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting boost = this.addSetting("boost", new NumberSetting("Boost", 2.0F, 0.1F, 10.0F).step(0.1F));
  setting: private final BooleanSetting outOfWater = this.addSetting("out-of-water", new BooleanSetting("Out Of Water", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/TridentUtilModule.java (1435 bytes, 35 lines)
- class: TridentUtilModule extends ClientModule
- super-name: 'trident-util' args-tail: , "Trident Util", "Use tridents out of water and charge them faster.", ModuleCategory.MOVEMENT
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting chargeScale = this.addSetting("scale", new NumberSetting("Charge Scale", 0.0F, 0.0F, 1.0F).step(0.1F));
  setting: private final BooleanSetting noWater = this.addSetting("no-water", new BooleanSetting("No Water", true));

## docs/porting/anubis/TriggerbotModule.java (9786 bytes, 217 lines)
- class: TriggerbotModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting reaction = this.addSetting("reaction", new NumberSetting("Reaction", 3.0F, 0.0F, 10.0F).step(1.0F));
  setting: private final ModeSetting crits = this.addSetting("crits", new ModeSetting("Crits", "Smart", "Off", "Smart", "Only"));
  setting: private final BooleanSetting holdAttack = this.addSetting("hold-attack", new BooleanSetting("Hold Attack", false));
  setting: private final BooleanSetting players = this.addSetting("players", new BooleanSetting("Players", true));
  setting: private final BooleanSetting hostiles = this.addSetting("hostiles", new BooleanSetting("Hostiles", false));
  setting: private final BooleanSetting invisible = this.addSetting("invisible", new BooleanSetting("Invisible", false));
  setting: private final BooleanSetting weaponsOnly = this.addSetting("weapons-only", new BooleanSetting("Weapons Only", true));
- hooks: onDisable, onEnable, onTick

## docs/porting/anubis/VanillaMode.java (366 bytes, 13 lines)
- class: VanillaMode extends ElytraFlightMode

## docs/porting/anubis/VanillaSpeedMode.java (2311 bytes, 76 lines)
- class: VanillaSpeedMode extends SpeedMode

## docs/porting/anubis/VehicleAntiKick.java (3908 bytes, 110 lines)
- class: VehicleAntiKick extends -
- hooks: onPacketSend, tick

## docs/porting/anubis/WTapRecodeModule.java (3062 bytes, 87 lines)
- class: WTapRecodeModule extends ClientModule
- super-name: 'w-tap-recode' args-tail: , "W Tap", "Resets your sprint right after a sprint hit so the next hit knocks back too.", ModuleCategory.COMBAT
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "W Tap", "W Tap", "S Tap"));
  setting: private final NumberSetting hold = this.addSetting("hold", new NumberSetting("Hold", 1.0F, 1.0F, 3.0F).step(1.0F));
- hooks: onDisable, onTick

## docs/porting/anubis/WaypointsModule.java (15898 bytes, 376 lines)
- class: WaypointsModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.ColorSetting;
  setting: import net.anubis.client.module.setting.KeySetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final StringListSetting points = this.addSetting("points", new StringListSetting("Waypoints"));
  setting: private final KeySetting addKey = this.addSetting("add-key", new KeySetting("Add Here Key", -1));
  setting: private final ActionSetting addHere = this.addSetting("add-here", new ActionSetting("Add Here", this::addHere));
  setting: private final BooleanSetting deaths = this.addSetting("deaths", new BooleanSetting("Death Waypoints", true));
  setting: private final NumberSetting deathMemory = this.addSetting("death-memory", new NumberSetting("Death Memory", 3.0F, 1.0F, 10.0F).step(1.0F));
  setting: private final BooleanSetting otherDimension = this.addSetting("other-dimension", new BooleanSetting("Show In Other Dimension", true));
  setting: private final BooleanSetting showDistance = this.addSetting("show-distance", new BooleanSetting("Show Distance", true));
  setting: private final NumberSetting maxDistance = this.addSetting("max-distance", new NumberSetting("Max Distance", 0.0F, 0.0F, 30000.0F).step(100.0F));
  setting: private final NumberSetting hideWithin = this.addSetting("hide-within", new NumberSetting("Hide Within", 3.0F, 0.0F, 32.0F).step(1.0F));
  setting: private final NumberSetting scale = this.addSetting("scale", new NumberSetting("Scale", 1.0F, 0.5F, 2.0F).step(0.1F));
  setting: private final ColorSetting color = this.addSetting("color", new ColorSetting("Color", -14006));
  setting: private final ColorSetting deathColor = this.addSetting("death-color", new ColorSetting("Death Color", -47814));
- hooks: onEnable, onRender2D, onTick

## docs/porting/anubis/WeaponInspectModule.java (19237 bytes, 472 lines)
- class: WeaponInspectModule extends ClientModule
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.KeySetting;
  setting: import net.anubis.client.module.setting.ModeSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final KeySetting key = this.addSetting("key", new KeySetting("Inspect Key", 70));
  setting: private final ModeSetting skin = this.addSetting("skin", new ModeSetting("Knife Skin", "Butterfly", "None", "Butterfly", "Karambit", "Katana"));
  setting: private final ModeSetting style = this.addSetting("style", new ModeSetting("Style", "Classic", "Classic", "Twirl"));
  setting: private final ModeSetting items = this.addSetting("items", new ModeSetting("Items", "Swords", "Swords", "Weapons", "Any Item"));
  setting: private final NumberSetting speed = this.addSetting("speed", new NumberSetting("Speed", 1.0F, 0.5F, 2.0F).step(0.05F));
  setting: private final NumberSetting knifeSize = this.addSetting("knife-size", new NumberSetting("Knife Size", 1.0F, 0.5F, 2.0F).step(0.05F));
  setting: private final BooleanSetting showArm = this.addSetting("show-arm", new BooleanSetting("Show Arm", true));
  setting: private final BooleanSetting deploy = this.addSetting("deploy", new BooleanSetting("Deploy Animation", true));
  setting: private final BooleanSetting slashTrail = this.addSetting("slash-trail", new BooleanSetting("Slash Trail", true));
  setting: private final NumberSetting trailLength = this.addSetting("trail-length", new NumberSetting("Trail Length", 0.14F, 0.05F, 0.35F).step(0.01F));
  setting: private final BooleanSetting sparkles = this.addSetting("sparkles", new BooleanSetting("Blade Sparkle", true));
  setting: private final BooleanSetting sneakSkips = this.addSetting("sneak-skips", new BooleanSetting("Sneak Skips Inspect", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/WeatherNotifierModule.java (2713 bytes, 77 lines)
- class: WeatherNotifierModule extends ClientModule
- super-name: 'weather-notifier' args-tail: , "Weather Notifier", "Shows an advancement-style toast when it starts raining.", ModuleCategory.MISC
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: private final BooleanSetting sound = this.addSetting("sound", new BooleanSetting("Sound", true));
- hooks: onDisable, onEnable

## docs/porting/anubis/XrayModule.java (5533 bytes, 144 lines)
- class: XrayModule extends ClientModule
- super-name: 'xray' args-tail: , "Xray", "Hide or fade everything but a block whitelist to see ores through terrain.", ModuleCategory.RENDER
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting opacity = this.addSetting("opacity", new NumberSetting("Opacity", 10.0F, 0.0F, 100.0F).step(1.0F));
  setting: private final BooleanSetting exposedOnly = this.addSetting("exposed-only", new BooleanSetting("Exposed Only", false));
- hooks: onDisable, onEnable, onTick

## docs/porting/anubis/ZoomModule.java (3966 bytes, 102 lines)
- class: ZoomModule extends ClientModule
- super-name: 'zoom' args-tail: , "Zoom", "Hold the key to zoom in.", ModuleCategory.VISUALS
  setting: import net.anubis.client.module.setting.BooleanSetting;
  setting: import net.anubis.client.module.setting.NumberSetting;
  setting: private final NumberSetting zoom = this.addSetting("zoom", new NumberSetting("Zoom", 4.0F, 1.5F, 20.0F).step(0.5F));
  setting: private final NumberSetting smoothness = this.addSetting("smoothness", new NumberSetting("Smoothness", 60.0F, 0.0F, 100.0F).step(5.0F));
  setting: private final BooleanSetting scroll = this.addSetting("scroll", new BooleanSetting("Scroll", true));
  setting: private final BooleanSetting lowerSensitivity = this.addSetting("lower-sensitivity", new BooleanSetting("Lower Sensitivity", true));
  setting: private final BooleanSetting cinematic = this.addSetting("cinematic", new BooleanSetting("Cinematic Camera", false));
- hooks: onDisable, onEnable
