package rap;

import com.fs.starfarer.api.impl.campaign.RuleBasedInteractionDialogPluginImpl;

/**
 * The vanilla rule-driven dialog, started from our own trigger instead of
 * "OpenInteractionDialog" so the planet's normal docking flow never runs.
 * Everything inside a conversation is handled by rules.csv as usual; the only
 * thing intercepted is our own "close the channel" option.
 */
public class RadioLinkPlugin extends RuleBasedInteractionDialogPluginImpl {

	public static final String TRIGGER = "RAPOpenChannel";
	public static final String OPT_CUT = "rap_cutLink";

	private final RadioDialogPlugin console;

	public RadioLinkPlugin(RadioDialogPlugin console) {
		super(TRIGGER);
		this.console = console;
	}

	@Override
	public void optionSelected(String text, Object optionData) {
		if (OPT_CUT.equals(optionData)) {
			console.disconnect();
			return;
		}
		super.optionSelected(text, optionData);
	}
}
