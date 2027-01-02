package solution

import (
	"fmt"
	"testing"
)

func TestContainerWithMostWater(t *testing.T) {
	tests := []struct {
		height []int
		want   int
	}{
		{[]int{1, 8, 6, 2, 5, 4, 8, 3, 7}, 49},
		{[]int{1, 1}, 1},
	}
	for _, tt := range tests {
		input := fmt.Sprintf("maxArea(%v)", tt.height)
		got := maxArea(tt.height)
		if got != tt.want {
			t.Errorf("%s = %d, want %d", input, got, tt.want)
		}
	}
}
