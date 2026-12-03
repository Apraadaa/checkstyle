/*
CovariantEquals


*/

package com.puppycrawl.tools.checkstyle.checks.coding.covariantequals;

public class InputCovariantEqualsEnumConstant {

    enum Operation {
        PLUS {
            boolean equals(Operation other) { // violation 'covariant equals'
                return other == this;
            }
        },
        MINUS;

        boolean equals(String other) { // violation 'covariant equals'
            return false;
        }
    }
}
