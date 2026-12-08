package justfatlard.quartz_tools.gametest;

import justfatlard.quartz_tools.Main;
import justfatlard.pandorical.gametest.CreativePlacing;
import justfatlard.pandorical.gametest.Smoke;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

/**
 * The quartz tools rank between iron and diamond, so they sit straight after the iron ones: the
 * four tools in Tools and Utilities, and the sword, spear and axe in Combat.
 */
public final class CreativeTabPlacing implements FabricClientGameTest {
	private static final String MOD_ID = "quartz-tools-justfatlard";

	@Override
	public void runTest(ClientGameTestContext context) {
		Smoke.run(context, MOD_ID, session -> CreativePlacing.check(session, MOD_ID)
			.after(CreativeModeTabs.TOOLS_AND_UTILITIES, Items.IRON_HOE, Main.QUARTZ_SHOVEL, Main.QUARTZ_PICKAXE, Main.QUARTZ_AXE, Main.QUARTZ_HOE)
			.after(CreativeModeTabs.COMBAT, Items.IRON_SWORD, Main.QUARTZ_SWORD)
			.after(CreativeModeTabs.COMBAT, Items.IRON_SPEAR, Main.QUARTZ_SPEAR)
			.after(CreativeModeTabs.COMBAT, Items.IRON_AXE, Main.QUARTZ_AXE)
			.verify());
		System.out.println("[quartz-tools test] PASSED CreativeTabPlacing");
	}
}
