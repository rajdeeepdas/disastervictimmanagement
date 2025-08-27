package edu.ucalgary.oop;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for FamilyGroup
 */
public class FamilyGroupTest {

    private FamilyGroup familyGroup;
    private DisasterVictim member1;
    private DisasterVictim member2;
    private static final int GROUP_ID = 1;

    @BeforeEach
    public void setUp() {
        // Create a family group and members for testing
        familyGroup = new FamilyGroup(GROUP_ID);
        member1 = new DisasterVictim(1, "John", "Doe");
        member2 = new DisasterVictim(2, "Jane", "Doe");
    }

    @Test
    public void testConstructorAndGetters() {
        // Test the constructor and getGroupID
        assertEquals(GROUP_ID, familyGroup.getGroupID());

        // Initially there should be no members
        DisasterVictim[] members = familyGroup.getMembers();
        assertNotNull(members);
        assertEquals(0, members.length);
    }

    @Test
    public void testAddMember() {
        // Add a member to the family group
        boolean added = familyGroup.addMember(member1);
        assertTrue(added);

        // Verify the member was added
        DisasterVictim[] members = familyGroup.getMembers();
        assertEquals(1, members.length);
        assertEquals(member1, members[0]);

        // Verify the member's family group was set
        assertEquals(familyGroup, member1.getFamilyGroup());
    }

    @Test
    public void testAddMultipleMembers() {
        // Add multiple members
        familyGroup.addMember(member1);
        familyGroup.addMember(member2);

        // Verify members were added
        DisasterVictim[] members = familyGroup.getMembers();
        assertEquals(2, members.length);

        // Members should include both added victims
        boolean foundMember1 = false;
        boolean foundMember2 = false;

        for (DisasterVictim member : members) {
            if (member.equals(member1)) {
                foundMember1 = true;
            }
            if (member.equals(member2)) {
                foundMember2 = true;
            }
        }

        assertTrue(foundMember1);
        assertTrue(foundMember2);
    }

    @Test
    public void testAddDuplicateMember() {
        // Add a member
        familyGroup.addMember(member1);

        // Try to add the same member again
        boolean addedAgain = familyGroup.addMember(member1);

        // Should return false since member is already in the group
        assertFalse(addedAgain);

        // Verify there's still only one member
        DisasterVictim[] members = familyGroup.getMembers();
        assertEquals(1, members.length);
    }

    @Test
    public void testRemoveMember() {
        // Add members
        familyGroup.addMember(member1);
        familyGroup.addMember(member2);

        // Remove one member
        boolean removed = familyGroup.removeMember(member1);
        assertTrue(removed);

        // Verify member was removed
        DisasterVictim[] members = familyGroup.getMembers();
        assertEquals(1, members.length);
        assertEquals(member2, members[0]);

        // Verify the member's family group was unset
        assertNull(member1.getFamilyGroup());
    }

    @Test
    public void testRemoveNonExistentMember() {
        // Add one member
        familyGroup.addMember(member1);

        // Try to remove a member that's not in the group
        boolean removed = familyGroup.removeMember(member2);

        // Should return false since member is not in the group
        assertFalse(removed);

        // Verify there's still one member
        DisasterVictim[] members = familyGroup.getMembers();
        assertEquals(1, members.length);
    }

    @Test
    public void testAddNullMember() {
        // Try to add a null member
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            familyGroup.addMember(null);
        });

        assertTrue(exception.getMessage().contains("member"));
    }

    @Test
    public void testEqualsAndHashCode() {
        // Create two family groups with same ID
        FamilyGroup group1 = new FamilyGroup(1);
        FamilyGroup group2 = new FamilyGroup(1);
        FamilyGroup group3 = new FamilyGroup(2);

        // Test equals
        assertEquals(group1, group2); // Same ID means same group
        assertNotEquals(group1, group3); // Different ID means different group

        // Test hash code
        assertEquals(group1.hashCode(), group2.hashCode());
        assertNotEquals(group1.hashCode(), group3.hashCode());
    }

    @Test
    public void testToString() {
        // Add members
        familyGroup.addMember(member1);
        familyGroup.addMember(member2);

        // Test the toString method
        String str = familyGroup.toString();

        assertTrue(str.contains(Integer.toString(GROUP_ID)));
        assertTrue(str.contains(Integer.toString(member1.getVictimID())));
        assertTrue(str.contains(Integer.toString(member2.getVictimID())));
    }

    @Test
    public void testMemberTransferToAnotherGroup() {
        // Create two family groups
        FamilyGroup group1 = new FamilyGroup(1);
        FamilyGroup group2 = new FamilyGroup(2);

        // Add member to first group
        group1.addMember(member1);

        // Verify member is in first group
        assertEquals(group1, member1.getFamilyGroup());

        // Add member to second group
        group2.addMember(member1);

        // Verify member is now in second group
        assertEquals(group2, member1.getFamilyGroup());

        // Verify member is no longer in first group
        DisasterVictim[] members = group1.getMembers();
        assertEquals(0, members.length);
    }
}
