package solution

func isValid(s string) bool {
    // OPTION 1: Brute force -> O(n^2)
    // Check string contains () [] {} -> O(n)
    // If contains, remove it -> O(n)
    // After all checked, if len(s) == 0 then true, false otherwise
    // for strings.Contains(s, "()") || strings.Contains(s, "[]") || strings.Contains(s, "{}") {
        
    //     // Remove occurrences of "()"
    //     s = strings.ReplaceAll(s, "()", "")
        
    //     // Remove occurrences of "[]"
    //     s = strings.ReplaceAll(s, "[]", "")
        
    //     // Remove occurrences of "{}"
    //     s = strings.ReplaceAll(s, "{}", "")
    // }
    // return len(s) == 0

    // OPTION 2: Stack
    // Iterate through s -> O(n)
    // If found opening brackets, push to the stack -> O(1)
    // If found closing brackets, pop the stack and match it
    // If not match, return false
    // If len(stacks) == 0 return true, false otherwise
    var stacks []rune
    brackets := map[rune]rune {
        '}': '{',
        ']': '[',
        ')': '(',
    }
    for _, char := range s{
        if expectedOpen, isClose := brackets[char]; isClose {
            if len(stacks) == 0 {
                return false
            }

            topElement := stacks[len(stacks) - 1]
            if topElement == expectedOpen {
                stacks = stacks[:len(stacks) - 1]
            } else {
                return false
            }
        } else {
            stacks = append(stacks, char)
        }
    }
    return len(stacks) == 0
}