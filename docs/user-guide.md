# CodeXP User Guide

[Back to CodeXP](../README.md)

- [Dashboard](#dashboard)
- [Collection](#collection)
- [Mini crest and XP effects](#mini-crest-and-xp-effects)
- [Preferences and guide](#preferences-and-guide)
- [Levels and choice credits](#levels-and-choice-credits)
- [Updating to 2.4.0](#updating-to-240)
- [Updating to 2.3.0](#updating-to-230)
- [Resetting progress](#resetting-progress)

## Dashboard

Open **CodeXP Dashboard** from the tool-window bar. Edit your nickname at the top;
your equipped crest, level, XP bar, percentage marker, and totals reflect progress
immediately. The collection button is separate from the choice-credit balance.

**Challenges** shows one active challenge per activity. `Challenge #3` means the
third challenge of that kind, not its position in the list. Recently updated
challenges move toward the top, while scrolling keeps your reading position.
**History** always shows completed challenges, newest first, with their original
challenge numbers and rewards. **Activity** shows the XP value and recorded count
for each event type.

## Collection

Collect **30 crests** across ten families and **24 titles** through levels,
completed challenges, and choice credits. The collection supports English and
Korean, search by name or unlock condition, and filters for owned, locked, and
available choice items. Locked names stay hidden behind a question mark and
blurred artwork; their unlock conditions remain visible.

Owned crests animate in the grid. Selecting an item emphasizes its animation and
opens inline controls without leaving the list. Opening an item marks just that item as seen. Selection alone never spends a credit or changes equipment:

- **Acquire for 1 credit** unlocks a choice item.
- **Equip** applies an owned item; newly acquired items are not equipped automatically.
- **Unequip** removes the equipped item.

The dashboard's **New** count includes earlier unseen rewards. Open it to see the first unseen crest, then titles, in catalog order. **View in collection** in a notification opens the reward from that notification instead. With at least two unseen items and writable storage, **Mark all as seen** clears the current marks across both tabs regardless of search or filters. It does not dismiss migration notices or change rewards.

Equipment is shared across project windows in the same IDE profile.

## Mini Crest And XP Effects

Your equipped crest and current level can remain visible even when the dashboard
is closed. Drag the mini crest to move it, including when it overlaps the caret or
XP text. Right-click it (or Control-click on Mac) to choose **96, 128, 164, or
256 px**, or hide it. **Find Action > CodeXP Mini Crest Options** opens the same
menu. Enable it or restore its position in **Settings > Tools > CodeXP > Mini crest**.

Typing and editor commands, including Enter, Tab, Backspace, and Delete, show XP
near the focused editor caret. Save, Build, Run, Debug, and menu or toolbar actions
show XP at the bottom center of the project window, even with no editor open.
Effects stay in the window where the action occurred.

When the mini crest is visible, XP events send streaks toward its center and light
up its outline. Rapid input is grouped to keep typing responsive. The crest dims
near the caret, XP text, or completion but remains draggable. It stays visible
behind the same IDE's dialogs and menus without covering their controls.
Achievement celebrations temporarily hide it.

Challenge completions, level ups, choice-credit rewards, and crest equipment have
their own celebrations. The dashboard keeps animating while visible, even when
another app has focus. Hidden dashboards and minimized windows pause animation;
the collection and mini crest also pause in inactive windows. Frame delivery
depends on the display and IDE workload.

## Preferences And Guide

The dashboard gear opens **Settings/Preferences > Tools > CodeXP**.

New installations use **CodeXP Notification**, **Celebratory** effects, and XP
labels. **Subtle** uses quieter decoration. **Reduce motion** keeps results visible
without movement, scaling, or particles; the macOS Reduce motion preference is
also respected. Dashboard values update immediately in every style.

Choose **IntelliJ Notification** for standard IDE notifications. Level-up and
choice-credit notifications, challenge-completion notifications, and gained-XP
labels can be disabled independently. Upgrades keep these choices.

The dashboard guide button or **Tools > CodeXP Guide and Updates** opens the
introduction and update notices in a separate window. You can skip, resume, or
replay the guide without changing your progress.

## Levels And Choice Credits

Levels end at **150 MAX**. A new profile needs **900 XP** for level 2 and
**1,651,968 cumulative XP** for level 150. Per-level requirements grow to a ceiling
of **15,000 XP**. Action XP, challenge goals, and challenge rewards are unchanged
from 2.2.0. For example, typing alone earns 300 XP after 100 keystrokes including
the first challenge; completing the second typing challenge reaches level 2 at
300 keystrokes.

After MAX, the first choice credit takes **50,000 newly eligible XP**. Each earned
credit raises the next requirement by **5,000 XP**, up to **100,000 XP** from the
11th credit onward. Spending credits does not lower the requirement, and the
migration gift does not raise it. Large rewards can earn multiple credits; leftover
XP carries forward without daily limits.

One credit acquires one of the ten choice crests or eight choice titles. Automatic
challenge unlocks use the highest **completed challenge number of any one
activity**, not the current challenge number or a sum across activities.

## Updating To 2.4.0

Updating from 2.3.0 keeps your XP, equipment, credits and unseen items. Earlier unlocks are counted without replaying celebrations. If upgrading directly from 2.2.x, the following migration still applies.

## Updating To 2.3.0

Update the plugin and restart the IDE. No manual database migration, export/import,
or reset is needed. Cumulative XP, active challenges, History, Activity counts,
nickname, and preferences are preserved.

Eligible level and completed-challenge collection rewards are granted once,
without changing equipment or replaying old celebrations. Existing profiles with
XP receive **one transition choice credit**. Acknowledging the update summary
dismisses it across project windows.

The current level uses the new curve and stops at 150. A one-time adjustment
preserves progress earned under the earlier capped progression. This adjustment
does not add to Total XP or become choice credits. New XP uses the slower pace.
If the previous formula gave a level above 150 at migration, that legacy level
remains visible separately.

For example, a returning player with **450 total XP** keeps level 2 and about 48%
progress toward level 3, with **495 XP** still needed. A new player with 450 XP is
halfway to level 2. Some high-level profiles can display a higher recalculated
level because 2.2.0 had no per-level cost ceiling: **215,902 total XP**, previously
level 75, becomes level 83 without changing the XP balance.

Historical excess XP is preserved but **not converted into a stockpile of credits**.
A profile already at MAX on migration from 2.2.0 earns its first post-cap credit
after another 50,000 XP. Profiles below the cap start credit progress at their
adjusted cap. Earlier 2.3.0 candidates retain earned credits, spending, and actual
partial XP; the earned post-cap count sets the next requirement.

Progress lives locally in your IDE profile and is shared by projects in that IDE
instance. Collection ownership, credits, and migration records are saved
atomically, separately from legacy progress. Opening 2.2.0 does not erase the
collection records. Back up the **whole IDE configuration**. If collection storage
cannot be read safely, CodeXP blocks collection changes rather than issuing rewards
again.

When upgrading from 2.1.1, the old completed-challenge visibility option becomes
the always-available History tab. Recent-event ordering starts with new activity.
Challenge numbers are derived from existing progression; unrecognized records are
shown without invented numbers.

## Resetting Progress

**Reset all CodeXP data and settings** asks for confirmation. Confirming permanently
clears XP, levels, challenges, History, Activity, preferences, collections,
equipment, credits, guide history, and migration progress. **Only your nickname is
kept.** The level-1 crest and default settings become available as on a fresh profile.

Cancel leaves everything unchanged. If saving the reset fails, existing records
remain intact. Older profile backups cannot restore prior collection rewards;
new challenge records can identify progress made in 2.2.0 after a reset. Project
files and other IDE settings are unaffected.
