package example;

import mindustry.Vars;
import mindustry.entities.bullet.*;
import mindustry.mod.*;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.production.*;

public class ExampleJavaMod extends Mod {

    public ExampleJavaMod() {
    }

    @Override
    public void init() {
        // Se ejecuta cuando todo el contenido del juego ya cargó
        Vars.content.blocks().each(block -> {

            // 1. Almacenamiento mínimo de 15,000 en todas las estructuras y líquidos
            if (block.hasItems && block.itemCapacity < 15000) {
                block.itemCapacity = 15000;
            }
            if (block.hasLiquids && block.liquidCapacity < 15000f) {
                block.liquidCapacity = 15000f;
            }

            // 2. Fábricas x15 más rápidas y con salida x15 de objetos y líquidos
            if (block instanceof GenericCrafter) {
                GenericCrafter crafter = (GenericCrafter) block;
                crafter.craftTime = Math.max(1f, crafter.craftTime / 15f);

                if (crafter.outputItems != null) {
                    for (ItemStack stack : crafter.outputItems) {
                        stack.amount *= 15;
                    }
                }
                if (crafter.outputLiquids != null) {
                    for (LiquidStack stack : crafter.outputLiquids) {
                        stack.amount *= 15f;
                    }
                }
            }

            // 3. Taladros y bombas de líquidos x15 más rápidos
            if (block instanceof Drill) {
                Drill drill = (Drill) block;
                drill.drillTime = Math.max(1f, drill.drillTime / 15f);
            }
            if (block instanceof Pump) {
                Pump pump = (Pump) block;
                pump.pumpAmount *= 15f;
            }

            // 4. Daño x15 en todas las torretas (balas, láseres y líquidos)
            if (block instanceof ItemTurret) {
                ItemTurret turret = (ItemTurret) block;
                turret.ammoTypes.each((item, bullet) -> multiplicarDano(bullet));
            }
            if (block instanceof PowerTurret) {
                PowerTurret turret = (PowerTurret) block;
                if (turret.shootType != null) {
                    multiplicarDano(turret.shootType);
                }
            }
            if (block instanceof LiquidTurret) {
                LiquidTurret turret = (LiquidTurret) block;
                turret.ammoTypes.each((liquid, bullet) -> multiplicarDano(bullet));
            }
        });
    }

    private void multiplicarDano(BulletType bullet) {
        bullet.damage *= 15f;
        bullet.splashDamage *= 15f;
    }
}
