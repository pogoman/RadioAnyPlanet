package rap;

import org.lwjgl.input.Keyboard;

import com.fs.starfarer.api.BaseModPlugin;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.util.Misc;

/**
 * Everything this mod registers is transient, and it stores nothing in the
 * save, so it can be added to or removed from a game at any time.
 */
public class RAPModPlugin extends BaseModPlugin {

	@Override
	public void onGameLoad(boolean newGame) {
		CargoStash.discard();
		Global.getSector().getListenerManager().addListener(new RadioHotkeyListener(), true);
		Global.getSector().addTransientScript(new CargoStash.Watchdog());

		int key = RAPConfig.hotkey();
		if (RAPConfig.showHint() && key > 0) {
			String name = Keyboard.getKeyName(key);
			Global.getSector().getCampaignUI().addMessage(
					"Radio Any Planet: press " + name + " to open the comms console.",
					Misc.getTextColor(), name, null, Misc.getHighlightColor(), null);
		}
	}

	@Override
	public void beforeGameSave() {
		// cannot normally happen (no saving with a dialog open), but never let a
		// save be written with the player's cargo parked in the stash
		CargoStash.restore();
	}
}
