class Solution:
    def decodeString(self, s: str) -> str:
        stack = []
        for token in s:
            if token == ']':
                temp_stack = []
                while stack and stack[-1] != '[':
                    temp_stack.append(stack.pop())

                stack.pop()
                
                occurence = []
                while stack and stack[-1].isdigit():
                    occurence.insert(0, stack.pop())
                
                occurence = int(''.join(occurence))
                temp_stack = occurence * temp_stack[::-1]

                stack.extend(temp_stack)
            
            else:
                stack.append(token)
        
        return ''.join(stack)