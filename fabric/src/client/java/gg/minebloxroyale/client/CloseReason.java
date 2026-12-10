package gg.minebloxroyale.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * (2.2.0, players' Melty on 2.1.0.1: "closed right after starting", with no crash; the log only had Minecraft's own
 * "Stopping!") Says in latest.log what closed the game, the moment it's asked to: every way out goes through
 * Minecraft.stop() (MinecraftStopMixin), and who called it tells which. Minecraft's own loop calls it once the window
 * has been asked to close (its X, Alt+F4, the taskbar, Windows, or another program closing it); the title screen's
 * Quit Game button and the out-of-memory screen's Quit call it themselves. A crash or a forced end (Task Manager)
 * never gets here: LastRun tells those at the next start.
 */
public final class CloseReason {
	private static final Logger LOG = LogManager.getLogger("MinebloxRoyale");
	private static volatile boolean told;

	private CloseReason() {
	}

	/** From Minecraft.stop(): one line in latest.log, the first time only (the loop calls it again while it ends). */
	public static void onStop() {
		if (told) return;
		told = true;
		try {
			StackWalker.StackFrame caller = StackWalker.getInstance().walk(frames -> frames
					.dropWhile(f -> !(f.getMethodName().equals("stop") && f.getClassName().equals(Minecraft.class.getName())))
					.skip(1).findFirst().orElse(null));
			Screen screen = Minecraft.getInstance().gui.screen();
			long started = ProcessHandle.current().info().startInstant().map(java.time.Instant::toEpochMilli).orElse(0L);
			String after = started > 0 ? ", " + (System.currentTimeMillis() - started) / 1000 + " s after the game started" : "";
			LOG.info("BR: closing: {}, with {} open{}", why(caller), screen == null ? "no screen" : screen.getClass().getSimpleName(), after);
		} catch (RuntimeException e) { // never in the way of the game closing
			LOG.info("BR: closing ({})", e.toString());
		}
	}

	private static String why(StackWalker.StackFrame caller) {
		if (caller == null) return "for a reason Minecraft didn't say";
		String cls = caller.getClassName();
		String simple = cls.substring(cls.lastIndexOf('.') + 1);
		if (cls.equals(Minecraft.class.getName()) && caller.getMethodName().equals("runTick"))
			return "the game window was closed (its X, Alt+F4, the taskbar, Windows, or another program closing it)";
		if (simple.equals("TitleScreen")) return "the player pressed Quit Game on the title screen";
		if (simple.equals("OutOfMemoryScreen")) return "the player pressed Quit on Minecraft's out-of-memory screen";
		return "asked by " + simple + "." + caller.getMethodName();
	}
}
