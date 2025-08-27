package edu.ucalgary.oop;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Represents a family group of disaster victims.
 */
public class FamilyGroup {

    private final int groupID;
    private final Set<DisasterVictim> members = new HashSet<>();

    // Constructor
    public FamilyGroup(int groupID) {
        this.groupID = groupID;
    }

    // Get the group ID
    public int getGroupID() {
        return groupID;
    }

    // Get current members
    public DisasterVictim[] getMembers() {
        return members.toArray(new DisasterVictim[0]);
    }

    // Add a member to the group
    public boolean addMember(DisasterVictim member) {
        if (member == null) {
            throw new IllegalArgumentException("Cannot add null member to family group");
        }

        // If member already in this group, do nothing
        if (members.contains(member)) {
            return false;
        }

        // If member belongs to another group, remove from that group first
        FamilyGroup currentGroup = member.getFamilyGroup();
        if (currentGroup != null && currentGroup != this) {
            currentGroup.removeMember(member);
        }

        // Add member and set their family group
        members.add(member);
        member.setFamilyGroup(this);
        return true;
    }

    // Remove a member from the group
    public boolean removeMember(DisasterVictim member) {
        if (member == null) {
            return false;
        }
        boolean removed = members.remove(member);
        if (removed) {
            member.setFamilyGroup(null);
        }
        return removed;
    }

    // Equals and hashCode based on groupID
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof FamilyGroup)) return false;
        FamilyGroup other = (FamilyGroup) obj;
        return this.groupID == other.groupID;
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupID);
    }

    // toString method
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FamilyGroup{groupID=").append(groupID).append(", members=[");

        for (DisasterVictim member : members) {
            sb.append(member.getVictimID()).append(", ");
        }

        if (!members.isEmpty()) {
            sb.setLength(sb.length() - 2); // Remove trailing comma
        }

        sb.append("]}");
        return sb.toString();
    }
}
