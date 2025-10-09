package seedu.address.logic.commands;

import seedu.address.model.Model;

/**
 * Displays all items in the address book / inventory / task list.
 */
public class ViewAllCommand extends Command {

    public static final String COMMAND_WORD = "viewall";

    @Override
    public CommandResult execute(Model model) {
        requireNonNull(model);
        // For now, just return a placeholder message
        return new CommandResult("ViewAllCommand executed: displaying all items (stub).");
    }
}