" Here are the contents of my ~/.vimrc file
"
" The ~ symbol is a shortcut to the user directory
" The . character makes a file hidden (although "ls -a" reveals it)
"
" vimrc means "vim run commands"
" It is analogous to bashrc and zshrc: "bash run commands" and "zsh run commands"
"
" In the lines that follow, I set the values of various options
"
" To read up on each option, you can type the command ":help [optionName]" in normal mode
" For example, you can type the command ":help tabstop" in normal mode to read up on tabstop
"
" Make a tab count for four spaces
set tabstop=4
" Make an indent count for four spaces
set shiftwidth=4
" Replace tabs with spaces
set expandtab
" Add line numbering
set number
" Add syntax highlighting
syntax on
