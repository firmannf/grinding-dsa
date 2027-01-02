package solution

import (
	"testing"
)

func TestValidParentheses(t *testing.T) {
	tests := []struct {
		s    string
		want bool
	}{
		{"()", true},
		{"()[]{}", true},
		{"(]", false},
		{"([])", true},
		{"([)]", false},
	}
	for _, tt := range tests {
		got := isValid(tt.s)
		if got != tt.want {
			t.Errorf("isValid(%q) = %v, want %v", tt.s, got, tt.want)
		}
	}
}
