package Arena.utils;

import Arena.config.BotConfig;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Member;

import java.util.List;

public class PermissionUtils {

    public static boolean isBotOwner(String userId) {
        return userId != null && userId.equals(BotConfig.OWNER_USER_ID);
    }

    public static boolean isBotOwner(Member member) {
        return member != null && isBotOwner(member.getId());
    }

    public static boolean isModerator(Member member, BotConfig config) {
        if (member == null) {
            return false;
        }

        if (isBotOwner(member)) {
            return true;
        }

        List<String> modRoles = config.getModRoles();
        return member.getRoles().stream()
                .anyMatch(role -> modRoles.contains(role.getId()));
    }

    public static boolean isAdmin(Member member, BotConfig config) {
        if (member == null) {
            return false;
        }

        if (isBotOwner(member)) {
            return true;
        }

        List<String> adminRoles = config.getAdminRoles();
        
        return member.getRoles().stream()
                .anyMatch(role -> adminRoles.contains(role.getId()));
    }

    public static boolean isHighManagement(Member member, BotConfig config) {
        if (member == null) {
            return false;
        }

        if (isBotOwner(member)) {
            return true;
        }

        // Literal server owner is always high management
        if (member.isOwner()) return true;

        // Only Management and Owner (Overseer is removed from here for approval logic)
        List<String> highManagementRoles = java.util.Arrays.asList(
                BotConfig.MANAGER_ROLE_ID,
                BotConfig.EXECUTIVE_ROLE_ID
        );

        return member.getRoles().stream()
                .anyMatch(role -> highManagementRoles.contains(role.getId()));
    }



    public static boolean isLead(Member member, BotConfig config) {
        if (member == null) {
            return false;
        }

        if (isBotOwner(member)) {
            return true;
        }

        List<String> leadRoles = config.getLeadRoles();
        return member.getRoles().stream()
                .anyMatch(role -> leadRoles.contains(role.getId()));
    }

    public static boolean canModerate(Member moderator, Member target) {
        if (moderator == null || target == null) return false;

        if (isBotOwner(moderator)) return true;
        
        // Server owner can always moderate anyone else
        if (moderator.isOwner()) return true;
        
        // Cannot moderate the server owner
        if (target.isOwner()) return false;

        // follows Discord's native role hierarchy order
        return moderator.canInteract(target);
    }
}